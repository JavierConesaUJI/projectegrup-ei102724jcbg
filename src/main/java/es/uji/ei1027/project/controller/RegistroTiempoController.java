package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.RegistroTiempoDao;
import es.uji.ei1027.project.model.RegistroTiempo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/registroTiempo")
public class RegistroTiempoController {

    private RegistroTiempoDao registroTiempoDao;

    @Autowired
    public void setRegistroTiempoDao(RegistroTiempoDao registroTiempoDao) {
        this.registroTiempoDao = registroTiempoDao;
    }

    @RequestMapping("/list")
    public String listRegistrosTiempo(Model model) {
        model.addAttribute("registrosTiempo", registroTiempoDao.getRegistrosTiempo());
        return "registroTiempo/list";
    }

    @GetMapping("/add")
    public String addRegistroTiempo(Model model, @RequestParam("codCarrera") String codCarrera) {
        model.addAttribute("registroTiempo", new RegistroTiempo());
        model.addAttribute("codCarrera", codCarrera);
        return "registroTiempo/add";
    }

    @PostMapping("/add")
    public String processAddSubmit(@ModelAttribute RegistroTiempo registro, BindingResult bindingResult, @RequestParam("codCarrera") String codCarrera) {
        if (bindingResult.hasErrors())
            return "registroTiempo/add";
        registroTiempoDao.addRegistroTiempo(registro);
        return "redirect:/registroTiempo/porCarrera/" + codCarrera;
    }


    @RequestMapping(value="/update/{cod}", method = RequestMethod.GET)
    public String editRegistroTiempo(Model model, @PathVariable String cod) {
        model.addAttribute("registroTiempo", registroTiempoDao.getRegistroTiempo(cod));
        return "registroTiempo/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("registroTiempo") RegistroTiempo registro,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "registroTiempo/update";
        registroTiempoDao.updateRegistroTiempo(registro);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod) {
        registroTiempoDao.deleteRegistroTiempo(cod);
        return "redirect:../list";
    }


    @GetMapping("/porCarrera/{codCarrera}")
    public String listByCarrera(@PathVariable String codCarrera, Model model) {
        model.addAttribute("codCarrera", codCarrera);
        model.addAttribute("registrosTiempo",
                registroTiempoDao.getRegistrosPorCarrera(codCarrera));
        return "registroTiempo/listByCarrera";
    }

}
