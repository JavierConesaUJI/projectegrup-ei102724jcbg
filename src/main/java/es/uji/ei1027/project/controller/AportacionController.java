package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.AportacionDao;
import es.uji.ei1027.project.dao.CompeticionDao;
import es.uji.ei1027.project.dao.SponsorDao;
import es.uji.ei1027.project.model.Aportacion;
import es.uji.ei1027.project.model.Competicion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/aportacion")
public class AportacionController {
    private AportacionDao aportacionDao;
    private CompeticionDao competicionDao;
    private SponsorDao sponsorDao;
    @Autowired
    public void setAportacionDao(AportacionDao aportacionDao) {
        this.aportacionDao=aportacionDao;
    }

    @Autowired
    public void setCompeticionDao(CompeticionDao competicionDao) {  this.competicionDao = competicionDao;}

    @Autowired
    public void setSponsorDao(SponsorDao sponsorDao) {this.sponsorDao = sponsorDao;}

    @RequestMapping("/list")
    public String listAportacion(Model model) {
        model.addAttribute("aportacion", aportacionDao.getAportacion());
        return "aportacion/list";
    }

    @RequestMapping(value="/add/{codCompeticion}", method=RequestMethod.GET)
    public String addAportacion(@PathVariable String codCompeticion, Model model) {
        model.addAttribute("aportacion", new Aportacion());
        model.addAttribute("competicion", competicionDao.getCompeticion(codCompeticion));
        model.addAttribute("sponsors", sponsorDao.getSponsors());
        return "aportacion/add";
    }



    @RequestMapping(value="/delete/{codCompetion}{codSponsor}")
    public String processDelete(@PathVariable String codCompetion, @PathVariable String codSponsor) {
        aportacionDao.deleteAportacion(codCompetion, codSponsor);
        return "redirect:../list";
    }

    @RequestMapping(value="/addSponsor/{codCompeticion}", method=RequestMethod.POST)
    public String addSponsorToCompeticion(@PathVariable String codCompeticion, @ModelAttribute("aportacion") Aportacion aportacion) {
        aportacion.setCodCompeticion(codCompeticion);
        aportacionDao.addAportacion(aportacion);
        return "redirect:/competicion/list";
    }
}
