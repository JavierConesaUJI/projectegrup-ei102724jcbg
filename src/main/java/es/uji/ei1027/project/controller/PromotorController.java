package es.uji.ei1027.project.controller;


import es.uji.ei1027.project.dao.PromotorDao;
import es.uji.ei1027.project.model.Promotor;
import es.uji.ei1027.project.model.UserDetails;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/promotor")
public class PromotorController {

    private PromotorDao promotorDao;

    @Autowired
    public void setPromotorDao(PromotorDao promotorDao) {
        this.promotorDao = promotorDao;
    }

    @RequestMapping("/index")
    public String acceso(){
        return "promotor/index";
    }

    @RequestMapping("/list")
    public String listPromotores(Model model){
        model.addAttribute("promotores", promotorDao.getPromotores());
        return "promotor/list";
    }

    @RequestMapping(value="/add")
    public String addPromotor(Model model){
        model.addAttribute("promotor", new Promotor());
        return "promotor/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("promotor") Promotor promotor,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "promotor/add";
        promotorDao.addPromotor(promotor);
        return "redirect:list";
    }

    @RequestMapping(value="/update/{dni}", method = RequestMethod.GET)
    public String editPromotor(Model model, @PathVariable String dni){
        model.addAttribute("promotor", promotorDao.getPromotor(dni));
        return "promotor/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("promotor") Promotor promotor,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "promotor/update";
        promotorDao.updatePromotor(promotor);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{dni}")
    public String processDelete(@PathVariable String dni) {
        promotorDao.deletePromotor(dni);
        return "redirect:../list";
    }

    @RequestMapping(value = "/areaPersonal", method = RequestMethod.GET)
    public String viewPromotorArea(Model model, HttpSession session) {
        Promotor promotor = (Promotor) session.getAttribute("promotor");
        if (promotor != null) {
            model.addAttribute("promotor", promotor);
            return "promotor/areaPersonal";
        } else {
            return "redirect:/login";
        }
    }

    @RequestMapping(value="/ajustes", method = RequestMethod.GET)
    public String mostrarAjustes(HttpSession session, Model model) {
        if (session.getAttribute("user") == null)
            return "redirect:/login/promotor";
        Promotor promotor = (Promotor) session.getAttribute("user");
        model.addAttribute("promotor", promotor);
        return "promotor/ajustes";
    }


}
