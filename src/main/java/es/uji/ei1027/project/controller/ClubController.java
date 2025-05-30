package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.ClubDao;
import es.uji.ei1027.project.dao.ParticipanteDao;
import es.uji.ei1027.project.dao.PromotorDao;
import es.uji.ei1027.project.model.Club;
import es.uji.ei1027.project.model.Participante;
import es.uji.ei1027.project.model.Promotor;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public String listClubs(Model model) {
        model.addAttribute("clubs", clubDao.getClubs());
        return "club/list";
    }

    @RequestMapping("/areaPersonalClub")
    public String areaPersonalClub(Model model, HttpSession session) {
        Participante participante = (Participante) session.getAttribute("participante");

        Club club = clubDao.getClub(participante.getClubCif());

        if (club == null) {
            model.addAttribute("error", "No se encontró información del club");
            return "error";
        }

        String nombrePromotor = clubDao.getNombrePromotor(club.getDniPromotor());

        List<Participante> miembros = participanteDao.getParticipantesByClub(club.getCif());

        model.addAttribute("club", club);
        model.addAttribute("nombrePromotor", nombrePromotor);
        model.addAttribute("miembros", miembros); // AÑADIR ESTA LÍNEA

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

