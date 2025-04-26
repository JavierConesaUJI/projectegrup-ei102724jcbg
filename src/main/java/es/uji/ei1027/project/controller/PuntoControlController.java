package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.CarreraDao;
import es.uji.ei1027.project.dao.PuntoControlDao;
import es.uji.ei1027.project.model.Carrera;
import es.uji.ei1027.project.model.PuntoControl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@Controller
@RequestMapping("/puntoControl")
public class PuntoControlController {

    private PuntoControlDao puntoControlDao;
    private CarreraDao carreraDao;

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
        return "redirect:/puntoControl/porCarrera/" + puntoControl.getCodCarrera();
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(@ModelAttribute("puntoControl") PuntoControl puntoControl,
                                      BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "puntoControl/update";
        }
        puntoControlDao.updatePuntoControl(puntoControl);
        return "redirect:/puntoControl/porCarrera/" + puntoControl.getCodCarrera();
    }

    @RequestMapping(value="/delete/{cod}", method = RequestMethod.GET)
    public String processDelete(@PathVariable String cod){
        PuntoControl puntoControl = puntoControlDao.getPuntoControl(cod);

        puntoControlDao.deletePuntoControl(cod);

        if (puntoControl != null) {
            String codCarrera = puntoControl.getCodCarrera();

            return "redirect:/puntoControl/porCarrera/" + codCarrera;
        }
        return "redirect:/error"; // O una página de error
    }



    @RequestMapping("/porCarrera/{codCarrera}")
    public String listPuntosPorCarrera(@PathVariable String codCarrera, Model model) {
        model.addAttribute("puntosControl", puntoControlDao.getPuntosPorCarrera(codCarrera));
        model.addAttribute("codCarrera", codCarrera);
        return "puntoControl/listByCarrera";
    }

    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String addPuntoControl(@org.springframework.web.bind.annotation.RequestParam(required = false) String codCarrera,
                                  Model model) {
        PuntoControl puntoControl = new PuntoControl();
        if (codCarrera != null) {
            puntoControl.setCodCarrera(codCarrera);
        }
        model.addAttribute("puntoControl", puntoControl);
        return "puntoControl/add";
    }

    @RequestMapping(value="/update/{cod}", method = RequestMethod.GET)
    public String editPuntoControl(Model model, @PathVariable String cod) {
        model.addAttribute("puntoControl", puntoControlDao.getPuntoControl(cod));
        return "puntoControl/update";
    }


    @RequestMapping("/competicion/{codCompeticion}/list")
    public String listCompeticionCarreras(@PathVariable String codCompeticion, Model model) {
        // Obtener todas las carreras de la competición
        List<Carrera> carreras = carreraDao.getCarrerasByCompeticion(codCompeticion);
        model.addAttribute("carreras", carreras);
        model.addAttribute("codCompeticion", codCompeticion); // Pasamos el código de la competición
        return "competicion/list"; // Asegúrate de que esta vista exista
    }








}
