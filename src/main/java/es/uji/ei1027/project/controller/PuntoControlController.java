package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.PuntoControlDao;
import es.uji.ei1027.project.model.PuntoControl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/puntoControl")
public class PuntoControlController {

    private PuntoControlDao puntoControlDao;

    @Autowired
    public void setPuntoControlDao(PuntoControlDao puntoControlDao){
        this.puntoControlDao = puntoControlDao;
    }

    @RequestMapping("/list")
    public String listPuntosControl(Model model){
        model.addAttribute("puntosControl", puntoControlDao.getPuntosControl());
        return "puntoControl/list";
    }

    @RequestMapping(value="/add")
    public String addPuntoControl(Model model){
        model.addAttribute("puntoControl", new PuntoControl());
        return "puntoControl/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("puntoControl") PuntoControl puntoControl,
                                   BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "puntoControl/add";
        }
        puntoControlDao.addPuntoControl(puntoControl);
        return "redirect:list";
    }

    @RequestMapping(value="/update", method=RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("puntoControl") PuntoControl puntoControl,
            BindingResult bindingResult){

        if(bindingResult.hasErrors()){
            return "puntoControl/update";
        }
        puntoControlDao.updatePuntoControl(puntoControl);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod){
        puntoControlDao.deletePuntoControl(cod);
        return "redirect:../list";
    }
}
