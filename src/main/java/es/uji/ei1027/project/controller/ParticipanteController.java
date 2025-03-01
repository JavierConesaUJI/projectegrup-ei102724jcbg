package es.uji.ei1027.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import es.uji.ei1027.project.model.Participante;
import es.uji.ei1027.project.dao.ParticipanteDao;


@Controller
@RequestMapping("/participante")
public class ParticipanteController {
    private ParticipanteDao participanteDao;
    @Autowired
    public void setParticipanteDao(ParticipanteDao participanteDao) {
        this.participanteDao=participanteDao;
    }

    // Operacions: Crear, llistar, actualitzar, esborrar

    @RequestMapping("/list")
    public String listParticipantes(Model model) {
        model.addAttribute("participantes", participanteDao.getParticipantes());
        return "participante/list";
    }

    @RequestMapping(value="/add")
    public String addParticipante(Model model) {
        model.addAttribute("participante", new Participante());
        return "participante/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("participante") Participante participante,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "participante/add";
        participanteDao.addParticipante(participante);
        return "redirect:list";
    }

    @RequestMapping(value="/update/{dni}", method = RequestMethod.GET)
    public String editParticipante(Model model, @PathVariable String dni) {
        model.addAttribute("participante", participanteDao.getParticipante(dni));
        return "participante/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("participante") Participante participante,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "participante/update";
        participanteDao.updateParticipante(participante);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{dni}")
    public String processDelete(@PathVariable String dni) {
        participanteDao.deleteParticipante(dni);
        return "redirect:../list";
    }
}
