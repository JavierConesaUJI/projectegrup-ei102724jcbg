package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.ClubDao;
import es.uji.ei1027.project.dao.ParticipanteDao;
import es.uji.ei1027.project.model.Club;
import es.uji.ei1027.project.model.Participante;
import es.uji.ei1027.project.model.UserDetails;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/club")
public class ClubController {

    private ClubDao clubDao;
    private ParticipanteDao participanteDao;

    @Autowired
    public void setClubDao(ClubDao clubDao) {
        this.clubDao = clubDao;
    }

    @Autowired
    public void setParticipanteDao(ParticipanteDao participanteDao) {
        this.participanteDao = participanteDao;
    }

    @RequestMapping("/list")
    public String listClubs(@RequestParam(required = false) String nombre, Model model) {
        List<Club> clubs = clubDao.getClubs();

        if (nombre != null && !nombre.trim().isEmpty()) {
            clubs = clubs.stream()
                    .filter(c -> c.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                    .collect(Collectors.toList());
        }

        model.addAttribute("nombre", nombre);
        model.addAttribute("clubs", clubs);
        return "club/list";
    }


    @RequestMapping("/areaPersonalClub")
    public String areaPersonalClub(Model model, HttpSession session) {
        UserDetails user = (UserDetails) session.getAttribute("user");

        if (user == null || !user.getTipoUsuario().equals("participante")) {
            return "redirect:/login/participante";
        }

        String dniParticipante = user.getUsername();
        Participante participante = participanteDao.getParticipante(dniParticipante);

        if (participante == null) {
            session.invalidate();
            model.addAttribute("message", "Error: No se pudieron cargar sus datos de participante. Por favor, inicie sesión de nuevo.");
            return "redirect:/login";
        }
        model.addAttribute("participante", participante);

        // --- Lógica para mostrar la información del club ---
        if (participante.getClubCif() != null && !participante.getClubCif().isEmpty()) {
            Club club = clubDao.getClub(participante.getClubCif());
            if (club != null) {
                model.addAttribute("club", club);
                String nombrePromotor = clubDao.getNombrePromotor(club.getDniPromotor());
                List<Participante> miembros = participanteDao.getParticipantesByClub(club.getCif());

                model.addAttribute("nombrePromotor", nombrePromotor);
                model.addAttribute("miembros", miembros);
            } else {
                // El participante tiene un CIF de club, pero el club no existe en la BD
                model.addAttribute("message", "Hubo un error al cargar la información de tu club. El club podría no existir.");
            }
        } else {
            // El participante no tiene un club asignado (clubCif es null o vacío)
            model.addAttribute("message", "Actualmente no estás asociado a ningún club. ¡Anímate a unirte a uno!");
        }

        return "club/areaPersonalClub";
    }

    @RequestMapping(value="/add")
    public String addClub(Model model) {
        model.addAttribute("club", new Club());
        return "club/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("club") Club club,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "club/add";
        clubDao.addClub(club);
        return "redirect:list";
    }

    @RequestMapping(value="/update/{cif}", method = RequestMethod.GET)
    public String editClub(Model model, @PathVariable String cif) {
        model.addAttribute("club", clubDao.getClub(cif));
        return "club/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("club") Club club,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "club/update";
        clubDao.updateClub(club);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{cif}")
    public String processDelete(@PathVariable String cif) {
        clubDao.deleteClub(cif);
        return "redirect:../list";
    }
}

