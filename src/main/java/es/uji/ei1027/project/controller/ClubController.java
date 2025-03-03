package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.ClubDao;
import es.uji.ei1027.project.model.Club;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/club")
public class ClubController {

    private ClubDao clubDao;

    @Autowired
    public void setClubDao(ClubDao clubDao) {
        this.clubDao = clubDao;
    }

    @RequestMapping("/list")
    public String listClubs(Model model) {
        model.addAttribute("clubs", clubDao.getClubs());
        return "club/list";
    }

    @RequestMapping(value="/add")
    public String addClub(Model model) {
        model.addAttribute("club", new Club());
        return "club/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("club") Club club,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "club/add";
        clubDao.addClub(club);
        return "redirect:list";
    }

    @RequestMapping(value="/update/{cif}", method = RequestMethod.GET)
    public String editClub(Model model, @PathVariable String cif) {
        model.addAttribute("club", clubDao.getClub(cif));
        return "club/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("club") Club club,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "club/update";
        clubDao.updateClub(club);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{cif}")
    public String processDelete(@PathVariable String cif) {
        clubDao.deleteClub(cif);
        return "redirect:../list";
    }
}

