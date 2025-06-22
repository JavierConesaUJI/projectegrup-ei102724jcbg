package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.*;
import es.uji.ei1027.project.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;


@Controller
@RequestMapping("/registroTiempo")
public class RegistroTiempoController {

    @Autowired
    private RegistroTiempoDao registroTiempoDao;

    @Autowired
    private CarreraDao carreraDao;

    @Autowired
    private ParticipanteDao participanteDao;

    @Autowired
    private PuntoControlDao puntoControlDao;

    @Autowired
    private InscripcionDao inscripcionDao;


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
    public String addRegistroTiempo(Model model, @RequestParam("codCarrera") String codCarrera, @RequestParam("codCompeticion") String codCompeticion) {
        Carrera carrera = carreraDao.getCarrera(codCarrera);

        List<Inscripcion> inscripciones = inscripcionDao.getInscripcionesPorCarrera(codCarrera);
        List<PuntoControl> puntosControl = puntoControlDao.getPuntosPorCarrera(codCarrera);

        Map<String, String> nombresParticipantes = new HashMap<>();
        for (Inscripcion inscripcion : inscripciones) {
            Participante p = participanteDao.getParticipante(inscripcion.getDniParticipante());
            if (p != null) {
                nombresParticipantes.put(inscripcion.getCod(), p.getNombre() + " " + p.getApellido());
            }
        }

        RegistroTiempo nuevoRegistro = new RegistroTiempo();
        nuevoRegistro.setCod("RT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());

        model.addAttribute("registroTiempo", nuevoRegistro);
        model.addAttribute("carrera", carrera);
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("inscripciones", inscripciones);
        model.addAttribute("puntosControl", puntosControl);
        model.addAttribute("nombresParticipantes", nombresParticipantes);

        return "registroTiempo/add";
    }

    @PostMapping("/add")
    public String processAddSubmit(@ModelAttribute("registroTiempo") RegistroTiempo registro,
                                   BindingResult bindingResult,
                                   @RequestParam("codCarrera") String codCarrera,
                                   @RequestParam("codCompeticion") String codCompeticion,
                                   Model model) {

        if (bindingResult.hasErrors()) {
            System.out.println("Errores en el formulario: " + bindingResult.getAllErrors());
            return addRegistroTiempo(model, codCarrera, codCompeticion);
        }
        registroTiempoDao.addRegistroTiempo(registro);
        return "redirect:/registroTiempo/porCarrera/" + codCarrera + "?codCompeticion=" + codCompeticion;
    }



    @GetMapping("/update/{cod}")
    public String editRegistroTiempo(Model model,
                                     @PathVariable("cod") String cod,
                                     @RequestParam("codCarrera") String codCarrera,
                                     @RequestParam("codCompeticion") String codCompeticion) {

        addRegistroTiempo(model, codCarrera, codCompeticion);
        model.addAttribute("registroTiempo", registroTiempoDao.getRegistroTiempo(cod));
        return "registroTiempo/update";
    }

    @PostMapping("/update")
    public String processUpdateSubmit(@ModelAttribute("registroTiempo") RegistroTiempo registro,
                                      BindingResult bindingResult,
                                      @RequestParam("codCarrera") String codCarrera,
                                      @RequestParam("codCompeticion") String codCompeticion,
                                      Model model) {
        if (bindingResult.hasErrors()) {
            return editRegistroTiempo(model, registro.getCod(), codCarrera, codCompeticion);
        }

        registroTiempoDao.updateRegistroTiempo(registro);
        return "redirect:/registroTiempo/porCarrera/" + codCarrera + "?codCompeticion=" + codCompeticion;
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod,
                                @RequestParam("codCarrera") String codCarrera,
                                @RequestParam("codCompeticion") String codCompeticion) {

        registroTiempoDao.deleteRegistroTiempo(cod);
        return "redirect:/registroTiempo/porCarrera/" + codCarrera + "?codCompeticion=" + codCompeticion;
    }


    @GetMapping("/porCarrera/{codCarrera}")
    public String listByCarrera(
            @PathVariable String codCarrera,
            @RequestParam("codCompeticion") String codCompeticion,
            @RequestParam(required = false) String nombreParticipante,
            @RequestParam(required = false) String puntoControl,
            @RequestParam(required = false, defaultValue = "asc") String orden, // Por defecto, ordenamos como clasificación
            Model model) {

        List<RegistroTiempo> registrosTiempo = registroTiempoDao.getRegistrosFiltradosYOrdenados(
                codCarrera, nombreParticipante, puntoControl, orden);

        Carrera carrera = carreraDao.getCarrera(codCarrera);
        Map<String, String> nombresParticipantes = new HashMap<>();
        Map<String, String> nombresPuntosControl = new HashMap<>();

        for (RegistroTiempo rt : registrosTiempo) {
            Inscripcion inscripcion = inscripcionDao.getInscripcion(rt.getCodInscripcion());
            if (inscripcion != null) {
                Participante participante = participanteDao.getParticipante(inscripcion.getDniParticipante());
                if (participante != null) {
                    nombresParticipantes.put(rt.getCodInscripcion(), participante.getNombre() + " " + participante.getApellido());
                }
            }
            PuntoControl pc = puntoControlDao.getPuntoControl(rt.getCodPuntoControl());
            if (pc != null) {
                nombresPuntosControl.put(rt.getCodPuntoControl(), pc.getLocalizacion());
            }
        }

        model.addAttribute("carrera", carrera);
        model.addAttribute("codCompeticion", codCompeticion);
        model.addAttribute("registrosTiempo", registrosTiempo);
        model.addAttribute("nombresParticipantes", nombresParticipantes);
        model.addAttribute("nombresPuntosControl", nombresPuntosControl);

        model.addAttribute("puntosDeControlDisponibles", puntoControlDao.getPuntosPorCarrera(codCarrera));

        model.addAttribute("nombreBuscado", nombreParticipante);
        model.addAttribute("puntoSeleccionado", puntoControl);
        model.addAttribute("orden", orden);

        return "registroTiempo/listByCarrera";
    }
    @GetMapping("/porCarreraViewer/{codCarrera}")
    public String listByCarreraViewer(
            @PathVariable String codCarrera,
            @RequestParam("codCompeticion") String codCompeticion,
            @RequestParam(required = false) String nombreParticipante,
            @RequestParam(required = false) String puntoControl,
            @RequestParam(required = false, defaultValue = "asc") String orden,
            Model model) {

        listByCarrera(codCarrera, codCompeticion, nombreParticipante, puntoControl, orden, model);

        return "registroTiempo/listByCarreraViewer";
    }


}
