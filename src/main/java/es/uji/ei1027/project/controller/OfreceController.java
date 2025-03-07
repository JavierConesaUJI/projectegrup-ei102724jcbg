package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.OfreceDao;
import es.uji.ei1027.project.model.Ofrece;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/ofrece")
public class OfreceController {

    private OfreceDao ofreceDao;

    @Autowired
    public void setOfreceDao(OfreceDao ofreceDao) {
        this.ofreceDao = ofreceDao;
    }

    @RequestMapping("/list")
    public String listOfrece(Model model) {
        model.addAttribute("ofreces", ofreceDao.getOfrece());
        return "ofrece/list";
    }

    @RequestMapping(value="/add")
    public String addOfrece(Model model){
        model.addAttribute("ofrece", new Ofrece());
        return "ofrece/add";
    }

    @RequestMapping(value="/add", method = RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("ofrece") Ofrece ofrece, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "ofrece/add";
        }
        ofreceDao.addOfrece(ofrece);
        return "redirect:list";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(@ModelAttribute("ofrece") Ofrece ofrece,
                                      BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "ofrece/update";
        }
        ofreceDao.updateOfrece(ofrece);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{codCompeticion},{dniVoluntario}")
    public String processDelete(@PathVariable String codCompeticion, String dniVoluntario){
        ofreceDao.deleteOfrece(codCompeticion, dniVoluntario);
        return "redirect:../list";
    }
}
