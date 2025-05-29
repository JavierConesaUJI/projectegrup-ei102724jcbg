package es.uji.ei1027.project.controller;
import es.uji.ei1027.project.dao.CarreraDao;
import es.uji.ei1027.project.model.Competicion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import es.uji.ei1027.project.model.Carrera;

import java.util.UUID;


@Controller
@RequestMapping("/carrera")
public class CarreraController {

    private CarreraDao carreraDao;
    @Autowired
    public void setCarreraDao(CarreraDao carreraDao) {
        this.carreraDao=carreraDao;
    }


    @RequestMapping("/list")
    public String listCarreras(Model model) {
        model.addAttribute("carrera", carreraDao.getCarrera());
        return "carrera/list";
    }

    @RequestMapping("/viewersList/{codCompeticion}")
    public String viewersListCarreras(@PathVariable String codCompeticion, Model model) {
        model.addAttribute("carreras", carreraDao.getCarrerasPorCompeticion(codCompeticion));
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("nombre", carreraDao.getCompeticion(codCompeticion).getNombre());
        return "carrera/viewersList";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("carrera") Carrera carrera,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "carrera/add";
        String generatedCode = generateRaceCode();
        carrera.setCod(generatedCode);


        carreraDao.addCarrera(carrera);
        return "redirect:/carrera/porCompeticion/" + carrera.getCodCompeticion();
    }

    @RequestMapping(value="/update/{cod}", method = RequestMethod.GET)
    public String editCarrera(Model model, @PathVariable String cod) {
        model.addAttribute("carrera", carreraDao.getCarrera(cod));
        return "carrera/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("carrera") Carrera carrera,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "carrera/update";
        carreraDao.updateCarrera(carrera);
        return "redirect:/carrera/porCompeticion/" + carrera.getCodCompeticion();
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod) {
        Carrera carrera = carreraDao.getCarrera(cod);
        if (carrera != null) {
            carreraDao.deleteCarrera(cod);
            return "redirect:/carrera/porCompeticion/" + carrera.getCodCompeticion();
        } else {
            return "redirect:/competicion/list";
        }
    }



    @RequestMapping("/porCompeticion/{codCompeticion}")
    public String listCarrerasPorCompeticion(@PathVariable String codCompeticion, Model model) {
        model.addAttribute("carreras", carreraDao.getCarrerasPorCompeticion(codCompeticion));
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("nombre", carreraDao.getCompeticion(codCompeticion).getNombre());
        return "carrera/listByCompeticion";
    }

    @RequestMapping("/porCompeticionViewer/{codCompeticion}")
    public String listCarrerasPorCompeticionViewer(@PathVariable String codCompeticion,
                                                   @RequestParam String dniParticipante,
                                                   Model model) {
        model.addAttribute("carreras", carreraDao.getCarrerasPorCompeticion(codCompeticion));
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("dniParticipante", dniParticipante);
        return "carrera/listByCompeticionViewer";
    }


    @RequestMapping(value="/add")
    public String addCarrera(@RequestParam(required = false) String codCompeticion,
                             Model model) {
        Carrera carrera = new Carrera();
        if (codCompeticion != null) {
            carrera.setCodCompeticion(codCompeticion);
            model.addAttribute("nombre", carreraDao.getCompeticion(codCompeticion).getNombre());
        }
        model.addAttribute("carrera", carrera);
        return "carrera/add";
    }

    @RequestMapping("/porParticipante/{dni}")
    public String listCarrerasPorParticipante(@PathVariable String dni, Model model) {
        model.addAttribute("carreras", carreraDao.getCarrerasPorParticipante(dni));
        model.addAttribute("codParticipante", dni);
        return "carrera/listByParticipante";
    }


    private String generateRaceCode() {
        return "R" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

}
