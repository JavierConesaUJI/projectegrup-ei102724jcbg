package es.uji.ei1027.project.controller;



import es.uji.ei1027.project.dao.CompeticionDao;
import es.uji.ei1027.project.model.Club;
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
@RequestMapping("/competicion")
public class CompeticionController {
    private CompeticionDao competicionDao;

    @Autowired
    public void setCompeticionDao(CompeticionDao competicionDao) {
        this.competicionDao = competicionDao;
    }

    @RequestMapping("/list")
    public String listCompeticiones(Model model) {
        model.addAttribute("competiciones", competicionDao.getCompeticion());
        return "competiciones/list";
    }

    @RequestMapping(value="/add")
    public String addCompeticiones(Model model) {
        model.addAttribute("competicion", new Competicion());
        return "competiciones/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("competicion") Competicion competicion,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "competicion/add";
        competicionDao.addCompeticion(competicion);
        return "redirect:list";
    }

    @RequestMapping(value="/update/{cod}", method = RequestMethod.GET)
    public String editClub(Model model, @PathVariable String cod) {
        model.addAttribute("competicion", competicionDao.getCompeticion(cod));
        return "competicion/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("competicion") Competicion competicion,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "competicion/update";
        competicionDao.updateCompeticion(competicion);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod) {
        competicionDao.deleteCompeticion(cod);
        return "redirect:../list";
    }
}
