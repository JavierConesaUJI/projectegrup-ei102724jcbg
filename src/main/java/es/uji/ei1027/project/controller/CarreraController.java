package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.CarreraDao;
import es.uji.ei1027.project.model.Participante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import es.uji.ei1027.project.model.Carrera;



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

    @RequestMapping(value="/add")
    public String addCarrera(Model model) {
        model.addAttribute("participante", new Participante());
        return "participante/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("carrera") Carrera carrera,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "participante/add";
        carreraDao.addCarrera(carrera);
        return "redirect:list";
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
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod) {
        carreraDao.deleteCarrera(cod);
        return "redirect:../list";
    }


}
