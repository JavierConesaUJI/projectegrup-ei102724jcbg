package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.CarreraDao;
import es.uji.ei1027.project.dao.InscripcionDao;
import es.uji.ei1027.project.dao.ParticipanteDao;
import es.uji.ei1027.project.model.Carrera;
import es.uji.ei1027.project.model.Inscripcion;
import es.uji.ei1027.project.model.Participante;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/inscripcion")
public class InscripcionController {
    private InscripcionDao inscripcionDao;

    @Autowired
    public void setInscripcionDao(InscripcionDao inscripcionDao) {
        this.inscripcionDao = inscripcionDao;
    }

    @RequestMapping("/list")
    public String listInscripcion(Model model) {
        model.addAttribute("inscripciones", inscripcionDao.getInscripcion());
        return "inscripcion/list";
    }

    @RequestMapping(value="/add")
    public String addInscripcion(Model model) {
        model.addAttribute("inscripcion", new Inscripcion());
        return "inscripcion/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("inscripcion") Inscripcion inscripcion,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "inscripcion/add";
        inscripcionDao.addInscripcion(inscripcion);
        return "redirect:list";
    }

    @RequestMapping(value="/update/{cod}", method = RequestMethod.GET)
    public String editInscripcion(Model model, @PathVariable String cod) {
        model.addAttribute("inscripcion", inscripcionDao.getInscripcion(cod));
        return "inscripcion/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("inscripcion") Inscripcion inscripcion,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "inscripcion/update";
        inscripcionDao.updateInscripcion(inscripcion);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod) {
        inscripcionDao.deleteInscripcion(cod);
        return "redirect:../list";
    }

    @Autowired
    ParticipanteDao participanteDao;

    @Autowired
    CarreraDao carreraDao;

    @RequestMapping("/inscribirCompeticion")
    public String inscribirCompeticion(@RequestParam String codCompeticion,
                                       HttpSession session,
                                       Model model) {

        Participante participante = (Participante) session.getAttribute("participante");
        if (participante == null){
            model.addAttribute("error", "Debes iniciar sesión como atleta para inscribirte.");
            return "inscripcion/error";
        }

        String dniParticipante = participante.getDni();

        List<Carrera> carreras = carreraDao.getCarrerasPorCompeticion(codCompeticion);
        List<Inscripcion> inscripcionesExistentes = inscripcionDao.getInscripcion();

        List<Carrera> carrerasInscritas = new ArrayList<>();

        for (Carrera carrera : carreras) {
            boolean yaInscrito = inscripcionesExistentes.stream()
                    .anyMatch(ins -> ins.getCodCarrera().equals(carrera.getCod()) &&
                            ins.getDniParticipante().equals(dniParticipante));
            if (!yaInscrito) {
                Inscripcion inscripcion = new Inscripcion();
                inscripcion.setCod(UUID.randomUUID().toString());
                inscripcion.setHora(new Date());
                inscripcion.setCodCarrera(carrera.getCod());
                inscripcion.setDniParticipante(dniParticipante);
                inscripcionDao.addInscripcion(inscripcion);
                carrerasInscritas.add(carrera);
            }
        }

        if (carrerasInscritas.isEmpty()) {
            model.addAttribute("error", "Ya estás inscrito en todas las carreras de esta competición.");
            return "inscripcion/error";
        }

        model.addAttribute("mensaje", "Te has inscrito correctamente a la competición.");
        model.addAttribute("carreras", carrerasInscritas);
        return "inscripcion/successCompeticion";
    }





}
