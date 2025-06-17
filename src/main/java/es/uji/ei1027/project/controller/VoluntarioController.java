package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.VoluntarioDao;
import es.uji.ei1027.project.model.Voluntario;
import es.uji.ei1027.project.validator.VoluntarioValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/voluntario")
public class VoluntarioController {

    private VoluntarioDao voluntarioDao;

    @Autowired
    public void setVoluntarioDao(VoluntarioDao voluntarioDao) {
        this.voluntarioDao = voluntarioDao;
    }

    @RequestMapping("/list")
    public String listVoluntarios(Model model) {
        model.addAttribute("voluntarios", voluntarioDao.getVoluntarios());
        return "voluntario/list";
    }

    @GetMapping("/add")
    public String addVoluntario(Model model) {
        Voluntario voluntario = new Voluntario();
        model.addAttribute("voluntario", voluntario);
        return "voluntario/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("voluntario") Voluntario voluntario, BindingResult bindingResult) {
        VoluntarioValidator voluntarioValidator = new VoluntarioValidator();
        voluntarioValidator.validate(voluntario, bindingResult);
        if (bindingResult.hasErrors()){
            return "voluntario/add";
        }
        voluntarioDao.addVoluntario(voluntario);
        return "redirect:list";
    }

    @RequestMapping(value="/update/{dni}", method = RequestMethod.GET)
    public String editVoluntario(Model model, @PathVariable String dni) {
        model.addAttribute("voluntario", voluntarioDao.getVoluntario(dni));
        return "voluntario/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(@ModelAttribute("voluntario") Voluntario voluntario, BindingResult bindingResult) {
        VoluntarioValidator voluntarioValidator = new VoluntarioValidator();
        voluntarioValidator.validate(voluntario, bindingResult);
        if (bindingResult.hasErrors()){
            return "voluntario/update";
        }
        voluntarioDao.updateVoluntario(voluntario);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{dni}")
    public String processDelete(@PathVariable String dni) {
        voluntarioDao.deleteVoluntario(dni);
        return "redirect:../list";
    }




}
