package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.AsignanDao;
import es.uji.ei1027.project.dao.CarreraDao;
import es.uji.ei1027.project.dao.VoluntarioDao;
import es.uji.ei1027.project.model.Asignan;
import es.uji.ei1027.project.model.PuntoControl;
import es.uji.ei1027.project.dao.PuntoControlDao;
import es.uji.ei1027.project.model.Voluntario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/asignan")
public class AsignanController {
    private AsignanDao asignanDao;
    @Autowired
    private PuntoControlDao puntoControlDao;

    @Autowired
    private CarreraDao carreraDao;

    @Autowired
    private VoluntarioDao voluntarioDao;

    @Autowired
    public void setAsignanDao(AsignanDao asignanDao) {
        this.asignanDao = asignanDao;
    }

    @RequestMapping("/list")
    public String listAsignanDao(Model model) {
        model.addAttribute("Asignaciones", asignanDao.getAsignan());
        return "asignan/list";
    }

    @RequestMapping(value="/add", method=RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute Asignan asignan) {
        asignanDao.addAsignan(asignan);

        PuntoControl puntoControl = puntoControlDao.getPuntoControl(asignan.getCodPuntoControl());

        if (puntoControl != null) {
            String codCarrera = puntoControl.getCodCarrera();
            String codCompeticion = carreraDao.getCarrera(codCarrera).getCodCompeticion();

            return "redirect:/puntoControl/porCarrera/" + codCarrera + "?codCompeticion=" + codCompeticion;
        }

        return "redirect:/error";
    }

    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String addAsignan(@RequestParam(required = false) String codPuntoControl, Model model) {
        Asignan asignan = new Asignan();
        if (codPuntoControl != null) {
            asignan.setCodPuntoControl(codPuntoControl);
        }

        PuntoControl puntoControl = puntoControlDao.getPuntoControl(codPuntoControl);
        if (puntoControl != null) {
            String codCarrera = puntoControl.getCodCarrera();
            model.addAttribute("codCarrera", codCarrera);

            String codCompeticion = carreraDao.getCarrera(codCarrera).getCodCompeticion();
            model.addAttribute("codCompeticion",codCompeticion);
        }

        List<Voluntario> voluntarios = voluntarioDao.getVoluntarios();
        model.addAttribute("voluntarios", voluntarios);

        model.addAttribute("asignan", asignan);
        model.addAttribute("codPuntoControl", codPuntoControl);
        return "asignan/add";
    }


    @RequestMapping(value = "/delete/{dniVoluntario}/{codPuntoControl}", method = RequestMethod.GET)
    public String deleteAsignan(@PathVariable String dniVoluntario, @PathVariable String codPuntoControl) {
        asignanDao.deleteAsignan(dniVoluntario, codPuntoControl);
        return "redirect:/asignan/voluntarios/" + codPuntoControl;
    }

    @RequestMapping(value="/delete/{dniVoluntario}/{codPuntoControl}")
    public String processDelete(@PathVariable String dniVoluntario, @PathVariable String codPuntoControlString) {
        asignanDao.deleteAsignan(dniVoluntario, codPuntoControlString);
        return "redirect:../list";
    }

    @RequestMapping("/voluntarios/{codPuntoControl}")
    public String listVoluntariosPorPuntoControl(@PathVariable String codPuntoControl, Model model) {
        List<Asignan> voluntarios = asignanDao.getVoluntariosByPuntoControl(codPuntoControl);
        model.addAttribute("voluntarios", voluntarios);
        PuntoControl puntoControl = puntoControlDao.getPuntoControl(codPuntoControl);
        String codCarrera = puntoControl.getCodCarrera();
        String codCompeticion = carreraDao.getCarrera(codCarrera).getCodCompeticion();
        model.addAttribute("codCarrera", puntoControl.getCodCarrera());
        model.addAttribute("codCompeticion", codCompeticion);

        return "asignan/voluntarios";
    }

    @RequestMapping("/porCarrera/{codCarrera}")
    public String listPuntosPorCarrera(@PathVariable String codCarrera,
                                       @RequestParam(value = "codCompeticion", required = false) String codCompeticion,
                                       Model model) {
        List<PuntoControl> puntos = puntoControlDao.getPuntosPorCarrera(codCarrera);
        model.addAttribute("puntosControl", puntos);
        model.addAttribute("codCarrera", codCarrera);
        model.addAttribute("codCompeticion", codCompeticion);
        return "puntoControl/listByCarrera";
    }
}