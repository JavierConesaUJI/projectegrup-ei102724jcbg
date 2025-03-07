package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.AportacionDao;
import es.uji.ei1027.project.dao.CarreraDao;
import es.uji.ei1027.project.model.Aportacion;
import es.uji.ei1027.project.model.Carrera;
import es.uji.ei1027.project.model.Participante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/aportacion")
public class AportacionController {
    private AportacionDao aportacionDao;
    @Autowired
    public void setAportacionDao(AportacionDao aportacionDao) {
        this.aportacionDao=aportacionDao;
    }


    @RequestMapping("/list")
    public String listAportacion(Model model) {
        model.addAttribute("aportacion", aportacionDao.getAportacion());
        return "aportacion/list";
    }

    @RequestMapping(value="/add")
    public String addAportacion(Model model) {
        model.addAttribute("aportacion", new Aportacion());
        return "aportacion/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("aportacion") Aportacion aportacion,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "aportacion/add";
        aportacionDao.addAportacion(aportacion);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{codCompetion}{codSponsor}")
    public String processDelete(@PathVariable String codCompetion, @PathVariable String codSponsor) {
        aportacionDao.deleteAportacion(codCompetion, codSponsor);
        return "redirect:../list";
    }
}
