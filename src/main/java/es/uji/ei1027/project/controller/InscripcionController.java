package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.InscripcionDao;
import es.uji.ei1027.project.model.Inscripcion;
import es.uji.ei1027.project.model.Participante;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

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

    @RequestMapping(value="/delete/{codCarrera}/{dniParticipante}", method = RequestMethod.GET)
    public String borrarInscripcion(@PathVariable String codCarrera,
                                    @PathVariable String dniParticipante) {

        inscripcionDao.deleteByCarreraAndParticipante(codCarrera, dniParticipante);
        return "redirect:/participante/index";
    }


    @GetMapping("/inscribirCarrera/{codCarrera}")
    public String inscribirCarreraPaso1(@PathVariable String codCarrera,
                                        HttpSession session,
                                        Model model) {
        Participante p = (Participante) session.getAttribute("participante");
        if (p == null) {
            model.addAttribute("error", "Debes iniciar sesión como atleta para inscribirte.");
            return "inscripciones/error";
        }
        String dni = p.getDni();

        boolean yaInscrito = inscripcionDao.getInscripcion().stream()
                .anyMatch(i -> i.getCodCarrera().equals(codCarrera) && i.getDniParticipante().equals(dni));
        if (yaInscrito) {
            model.addAttribute("error", "Ya estás inscrito en esta carrera.");
            return "inscripciones/error";
        }

        model.addAttribute("codCarrera", codCarrera);
        model.addAttribute("dniParticipante", dni);
        return "inscripciones/pago_simulado";
    }


    @PostMapping("/procesarPagoSimulado")
    public String procesarPagoSimulado(@RequestParam("codCarrera") String codCarrera,
                                       @RequestParam("dniParticipante") String dniParticipante,
                                       @RequestParam("numeroTarjeta") String numeroTarjeta,
                                       @RequestParam("fechaCaducidad") String fechaCaducidad,
                                       @RequestParam("cvv") String cvv,
                                       Model model) {


        boolean yaInscrito = inscripcionDao.getInscripcion().stream()
                .anyMatch(i -> i.getCodCarrera().equals(codCarrera) && i.getDniParticipante().equals(dniParticipante));
        if (yaInscrito) {
            model.addAttribute("error", "Ya estabas inscrito en esta carrera. La inscripción ya existía.");
            return "inscripciones/error"; // Puedes ajustar esta vista/mensaje si lo prefieres
        }

        Inscripcion ins = new Inscripcion();
        ins.setCod(UUID.randomUUID().toString().substring(0,20));
        ins.setCodCarrera(codCarrera);
        ins.setDniParticipante(dniParticipante);

        String nuevoDorsal = generateDorsal();
        ins.setDorsal(nuevoDorsal);

        inscripcionDao.addInscripcion(ins);

        model.addAttribute("mensaje", "¡Inscripción completada con éxito!");
        model.addAttribute("dorsal", nuevoDorsal);
        model.addAttribute("dni", dniParticipante);
        return "inscripciones/success";
    }

    private String generateDorsal() {
        return "N" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }
}
