package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.UsuarioDao;
import es.uji.ei1027.project.model.UserDetails;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import es.uji.ei1027.project.model.Participante;
import es.uji.ei1027.project.dao.ParticipanteDao;


@Controller
@RequestMapping("/participante")
public class ParticipanteController {
    private ParticipanteDao participanteDao;
    private UsuarioDao usuarioDao;

    @Autowired
    public void setParticipanteDao(ParticipanteDao participanteDao) {
        this.participanteDao=participanteDao;
    }

    @Autowired
    public void setUserDao(UsuarioDao usuarioDao) {this.usuarioDao=usuarioDao;}

    @RequestMapping("/list")
    public String listParticipantes(Model model) {
        model.addAttribute("participantes", participanteDao.getParticipantes());
        return "participante/list";
    }

    @RequestMapping(value="/add")
    public String addParticipante(Model model) {
        model.addAttribute("participante", new Participante());
        return "participante/add";
    }

    @RequestMapping(value="/add", method= RequestMethod.POST)
    public String processAddSubmit(@ModelAttribute("participante") Participante participante,
                                   BindingResult bindingResult,
                                   //@RequestParam("username") String username,
                                   @RequestParam("password") String password,
                                   HttpSession session) {
        if (bindingResult.hasErrors())
            return "participante/add";
        try {
            participanteDao.addParticipante(participante);
            UserDetails user = new UserDetails();
            user.setUsername(participante.getDni());
            //user.setUsername(username);
            user.setPassword(password);
            user.setTipoUsuario("participante");
            usuarioDao.addUser(user);
            session.setAttribute("user", user);
            session.setAttribute("participante", participante);

        }catch (DuplicateKeyException e){
            throw new ProjectException(
                    "Ya existe el participante " + participante.getNombre() + " con dni "
                    + participante.getDni(), "Clave duplicada");
        }
        return "redirect:index";
    }

    @RequestMapping(value="/update/{dni}", method = RequestMethod.GET)
    public String editParticipante(Model model, @PathVariable String dni) {
        model.addAttribute("participante", participanteDao.getParticipante(dni));
        return "participante/update";
    }

    @RequestMapping(value="/update", method = RequestMethod.POST)
    public String processUpdateSubmit(
            @ModelAttribute("participante") Participante participante,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "participante/update";
        participanteDao.updateParticipante(participante);
        return "participante/areaPersonalAtleta";
    }

    @RequestMapping(value="/delete/{dni}")
    public String processDelete(@PathVariable String dni) {
        usuarioDao.deleteUser(dni);
        participanteDao.deleteParticipante(dni);
        return "redirect:../list";
    }

    @GetMapping("/index")
    public String mostrarMenuParticipante(HttpSession session, Model model) {
        Participante participante = (Participante) session.getAttribute("participante");
        if (participante == null) {
            return "redirect:/login/participante";
        }
        model.addAttribute("participante", participante);
        return "participante/index";
    }

    @RequestMapping(value = "/areaPersonalAtleta", method = RequestMethod.GET)
    public String viewParticipanteArea(Model model, HttpSession session) {
        Participante participante = (Participante) session.getAttribute("participante");
        if (participante != null) {
            model.addAttribute("participante", participante);
            return "participante/areaPersonalAtleta";
        } else {
            return "redirect:/login";
        }
    }
}
