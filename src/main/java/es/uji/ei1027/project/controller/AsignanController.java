package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.AsignanDao;
import es.uji.ei1027.project.model.Asignan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/asignan")
public class AsignanController {
    private AsignanDao asignanDao;

    @Autowired
    public void setClubDao(AsignanDao asignanDao) {
        this.asignanDao = asignanDao;
    }

    @RequestMapping("/list")
    public String listAsignanDao(Model model) {
        model.addAttribute("Asignaciones", asignanDao.getAsignan());
        return "asignan/list";
    }

    @RequestMapping(value="/add")
    public String addAsignan(Model model) {
        model.addAttribute("asignan", new Asignan());
        return "asignan/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("asignan") Asignan asignan,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "asignan/add";
        asignanDao.addAsignan(asignan);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{dniVoluntario}{codPuntoControl}")
    public String processDelete(@PathVariable String dniVoluntario, @PathVariable String codPuntoControlString) {
        asignanDao.deleteAsignan(dniVoluntario, codPuntoControlString);
        return "redirect:../list";
    }
}
