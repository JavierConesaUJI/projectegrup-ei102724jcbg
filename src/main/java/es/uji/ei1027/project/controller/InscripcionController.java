package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.FichaClubDao;
import es.uji.ei1027.project.dao.InscripcionDao;
import es.uji.ei1027.project.model.FichaClub;
import es.uji.ei1027.project.model.Inscripcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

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

}
