package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.CarreraDao;
import es.uji.ei1027.project.dao.RegistroTiempoDao;
import es.uji.ei1027.project.model.RegistroTiempo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping("/registroTiempo")
public class RegistroTiempoController {

    private RegistroTiempoDao registroTiempoDao;

    @Autowired
    private CarreraDao carreraDao;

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
        String codCompeticion = carreraDao.getCarrera(codCarrera).getCodCompeticion();


        model.addAttribute("registroTiempo", new RegistroTiempo());
        model.addAttribute("codCarrera", codCarrera);
        model.addAttribute("codCompeticion", codCompeticion);
        return "registroTiempo/add";
    }

    @PostMapping("/add")
    public String processAddSubmit(@ModelAttribute RegistroTiempo registro,
                                   @RequestParam("codCarrera") String codCarrera,
                                   BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "registroTiempo/add";
        }
        registroTiempoDao.addRegistroTiempo(registro);
        String codCompeticion = carreraDao.getCarrera(codCarrera).getCodCompeticion();
        return "redirect:porCarrera/" + codCarrera + "?codCompeticion=" + codCompeticion;
    }




    @GetMapping("/update/{cod}")
    public String editRegistroTiempo(Model model, @PathVariable("cod") String cod, @RequestParam("codCarrera") String codCarrera) {
        RegistroTiempo rt = registroTiempoDao.getRegistroTiempo(cod);
        String codCompeticion = carreraDao.getCarrera(codCarrera).getCodCompeticion();

        model.addAttribute("registroTiempo", rt);
        model.addAttribute("codCarrera", codCarrera);
        model.addAttribute("codCompeticion", codCompeticion);
        return "registroTiempo/update";
    }

    @PostMapping("/update")
    public String processUpdateSubmit(@ModelAttribute("registroTiempo") RegistroTiempo registro, BindingResult bindingResult, @RequestParam("codCarrera") String codCarrera, Model model) {
        if (bindingResult.hasErrors()) {
            return "registroTiempo/update";
        }
        registroTiempoDao.updateRegistroTiempo(registro);
        String codCompeticion = carreraDao.getCarrera(codCarrera).getCodCompeticion();
        return "redirect:/registroTiempo/porCarrera/" + codCarrera + "?codCompeticion=" + codCompeticion;
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod) {
        registroTiempoDao.deleteRegistroTiempo(cod);
        return "redirect:../list";
    }


    @GetMapping("/porCarrera/{codCarrera}")
    public String listByCarrera(
            @PathVariable String codCarrera,
            @RequestParam("codCompeticion") String codCompeticion,
            Model model) {
        model.addAttribute("codCarrera", codCarrera);
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("registrosTiempo",
                registroTiempoDao.getRegistrosPorCarrera(codCarrera));
        return "registroTiempo/listByCarrera";
    }
    @GetMapping("/porCarreraViewer/{codCarrera}")
    public String listByCarreraViewer(
            @PathVariable String codCarrera,
            @RequestParam("codCompeticion") String codCompeticion,
            Model model) {
        model.addAttribute("codCarrera", codCarrera);
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("registrosTiempo",
                registroTiempoDao.getRegistrosPorCarrera(codCarrera));
        return "registroTiempo/listByCarreraViewer";
    }


}
