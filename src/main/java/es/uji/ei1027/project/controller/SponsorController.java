package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.SponsorDao;
import es.uji.ei1027.project.model.Sponsor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequestMapping("/sponsor")
public class SponsorController {

    private SponsorDao sponsorDao;

    @Autowired
    public void setSponsorDao(SponsorDao sponsorDao) {
        this.sponsorDao = sponsorDao;
    }

    @RequestMapping("/list")
    public String listSponsors(Model model) {
        model.addAttribute("sponsors", sponsorDao.getSponsors());
        return "sponsor/list";
    }

    @RequestMapping(value="/add")
    public String addSponsor(Model model) {
        model.addAttribute("sponsor", new Sponsor());
        return "sponsor/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("sponsor") Sponsor sponsor,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "sponsor/add";

        String generatedCode = generateSponsorCode();
        sponsor.setCod(generatedCode);

        sponsorDao.addSponsor(sponsor);
        return "redirect:/sponsor/list";
    }


    @RequestMapping(value="/update/{cod}", method = RequestMethod.GET)
    public String editSponsor(Model model, @PathVariable String cod) {
        model.addAttribute("sponsor", sponsorDao.getSponsor(cod));
        return "sponsor/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("sponsor") Sponsor sponsor,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "sponsor/update";
        sponsorDao.updateSponsor(sponsor);
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{cod}")
    public String processDelete(@PathVariable String cod) {
        sponsorDao.deleteSponsor(cod);
        return "redirect:../list";
    }


    private String generateSponsorCode() {
        return "S" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
