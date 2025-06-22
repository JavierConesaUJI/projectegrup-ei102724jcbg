package es.uji.ei1027.project.controller;
import es.uji.ei1027.project.dao.CarreraCategoriaEdadDao;
import es.uji.ei1027.project.dao.CarreraDao;
import es.uji.ei1027.project.dao.CategoriaEdadDao;
import es.uji.ei1027.project.model.Competicion;
import es.uji.ei1027.project.validator.CarreraValidator;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import es.uji.ei1027.project.model.Carrera;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;


@Controller
@RequestMapping("/carrera")
public class CarreraController {

    private CarreraDao carreraDao;
    private CategoriaEdadDao categoriaEdadDao;
    private CarreraCategoriaEdadDao carreraCategoriaEdadDao;
    @Autowired
    public void setCarreraDao(CarreraDao carreraDao) {
        this.carreraDao=carreraDao;
    }

    @Autowired
    public void setCategoriaEdadDao(CategoriaEdadDao categoriaEdadDao) {
        this.categoriaEdadDao = categoriaEdadDao;
    }

    @Autowired
    public void setCarreraCategoriaEdadDao(CarreraCategoriaEdadDao carreraCategoriaEdadDao) {
        this.carreraCategoriaEdadDao = carreraCategoriaEdadDao;
    }

    @RequestMapping("/list")
    public String listCarreras(Model model) {
        model.addAttribute("carrera", carreraDao.getCarrera());
        return "carrera/list";
    }

    @RequestMapping("/viewersList/{codCompeticion}")
    public String viewersListCarreras(@PathVariable String codCompeticion, Model model, HttpSession session){
        model.addAttribute("carreras", carreraDao.getCarrerasPorCompeticion(codCompeticion));
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("nombre", carreraDao.getCompeticion(codCompeticion).getNombre());

        session.getAttribute("returnUrl");

        return "carrera/viewersList";
    }

    @GetMapping(value="/add")
    public String addCarrera(@RequestParam String codCompeticion,
                             Model model) {
        Carrera carrera = new Carrera();
        if (codCompeticion != null) {
            carrera.setCodCompeticion(codCompeticion);
            model.addAttribute("nombre", carreraDao.getCompeticion(codCompeticion).getNombre());
        }
        model.addAttribute("categoriasEdadDisponibles", categoriaEdadDao.getCategoriaEdad());
        model.addAttribute("carrera", carrera);
        return "carrera/add";
    }

    @PostMapping(value="/add")
    public String processAddSubmit(@ModelAttribute("carrera") Carrera carrera,
                                   BindingResult bindingResult,
                                   Model model) {
        CarreraValidator carreraValidator = new CarreraValidator();
        carreraValidator.validate(carrera, bindingResult);
        if (bindingResult.hasErrors()){
            model.addAttribute("categoriasEdadDisponibles", categoriaEdadDao.getCategoriaEdad());
            if (carrera.getCodCompeticion() != null && !carrera.getCodCompeticion().isEmpty()) {
                Competicion competicion = carreraDao.getCompeticion(carrera.getCodCompeticion());
                if (competicion != null) {
                    model.addAttribute("nombre", competicion.getNombre());
                }
            }
            return "carrera/add";
        }
        String generatedCode = generateRaceCode();
        carrera.setCod(generatedCode);

        carreraDao.addCarrera(carrera);

        List<String> codCategoriasSeleccionadas = carrera.getCategoriasEdadSeleccionadas();
        if (codCategoriasSeleccionadas != null && !codCategoriasSeleccionadas.isEmpty()) {
            for (String codCategoria : codCategoriasSeleccionadas) {
                carreraCategoriaEdadDao.addCarreraCategoriaEdad(carrera.getCod(), codCategoria);
            }
        }

        return "redirect:/carrera/porCompeticion/" + carrera.getCodCompeticion();
    }

    @RequestMapping(value="/update/{cod}", method = RequestMethod.GET)
    public String editCarrera(Model model, @PathVariable String cod) {
        Carrera carrera = carreraDao.getCarrera(cod);
        model.addAttribute("carrera", carrera);

        model.addAttribute("categoriasEdadDisponibles", categoriaEdadDao.getCategoriaEdad());
        return "carrera/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(@ModelAttribute("carrera") Carrera carrera,
                                      BindingResult bindingResult,
                                      Model model) {
        CarreraValidator carreraValidator = new CarreraValidator();
        carreraValidator.validate(carrera, bindingResult);
        if (bindingResult.hasErrors()) {
            model.addAttribute("categoriasEdadDisponibles", categoriaEdadDao.getCategoriaEdad());
            if (carrera.getCodCompeticion() != null && !carrera.getCodCompeticion().isEmpty()) {
                Competicion competicion = carreraDao.getCompeticion(carrera.getCodCompeticion());
                if (competicion != null) {
                    model.addAttribute("nombre", competicion.getNombre());
                }
            }
            return "carrera/update";
        }
        carreraDao.updateCarrera(carrera);

        carreraCategoriaEdadDao.deleteCategoriasByCarrera(carrera.getCod());
        List<String> codCategoriasSeleccionadas = carrera.getCategoriasEdadSeleccionadas();
        if (codCategoriasSeleccionadas != null && !codCategoriasSeleccionadas.isEmpty()) {
            for (String codCategoria : codCategoriasSeleccionadas) {
                carreraCategoriaEdadDao.addCarreraCategoriaEdad(carrera.getCod(), codCategoria);
            }
        }

        return "redirect:/carrera/porCompeticion/" + carrera.getCodCompeticion();
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod) {
        Carrera carrera = carreraDao.getCarrera(cod);
        if (carrera != null) {
            carreraCategoriaEdadDao.deleteCategoriasByCarrera(cod);
            carreraDao.deleteCarrera(cod);
            return "redirect:/carrera/porCompeticion/" + carrera.getCodCompeticion();
        } else {
            return "redirect:/competicion/list";
        }
    }



    @RequestMapping("/porCompeticion/{codCompeticion}")
    public String listCarrerasPorCompeticion(
            @PathVariable String codCompeticion,
            @RequestParam(required = false) String orden,
            Model model) {

        List<Carrera> carreras = carreraDao.getCarrerasPorCompeticion(codCompeticion);

        // ↕️ Ordenación por distancia
        if ("asc".equals(orden)) {
            carreras.sort((c1, c2) -> Double.compare(c1.getDistancia(), c2.getDistancia()));
        } else if ("desc".equals(orden)) {
            carreras.sort((c1, c2) -> Double.compare(c2.getDistancia(), c1.getDistancia()));
        }

        model.addAttribute("carreras", carreras);
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("nombre", carreraDao.getCompeticion(codCompeticion).getNombre());

        return "carrera/listByCompeticion";
    }


    @RequestMapping("/porCompeticionViewer/{codCompeticion}")
    public String listCarrerasPorCompeticionViewer(@PathVariable String codCompeticion,
                                                   @RequestParam String dniParticipante,
                                                   @RequestParam(required = false) String orden,
                                                   Model model) {
        List<Carrera> carreras = carreraDao.getCarrerasPorCompeticion(codCompeticion);

        if ("asc".equalsIgnoreCase(orden)) {
            carreras.sort(Comparator.comparing(Carrera::getDistancia));
        } else if ("desc".equalsIgnoreCase(orden)) {
            carreras.sort(Comparator.comparing(Carrera::getDistancia).reversed());
        }

        model.addAttribute("carreras", carreras);
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("dniParticipante", dniParticipante);

        return "carrera/listByCompeticionViewer";
    }


    @RequestMapping("/porParticipante/{dni}")
    public String listCarrerasPorParticipante(@PathVariable String dni,
                                              @RequestParam(required = false) String orden,
                                              Model model) {
        List<Carrera> carreras = carreraDao.getCarrerasPorParticipante(dni);

        if ("asc".equalsIgnoreCase(orden)) {
            carreras.sort(Comparator.comparing(Carrera::getDistancia));
        } else if ("desc".equalsIgnoreCase(orden)) {
            carreras.sort(Comparator.comparing(Carrera::getDistancia).reversed());
        }

        model.addAttribute("codParticipante", dni);
        model.addAttribute("carreras", carreras);

        return "carrera/listByParticipante";
    }



    private String generateRaceCode() {
        return "R" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }


}
