package es.uji.ei1027.project.controller;

import es.uji.ei1027.project.dao.ParticipanteDao;
import es.uji.ei1027.project.dao.PromotorDao;
import es.uji.ei1027.project.dao.UsuarioDao;
import es.uji.ei1027.project.model.Participante;
import es.uji.ei1027.project.model.Promotor;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import es.uji.ei1027.project.model.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

class UserValidator implements Validator {
    @Override
    public boolean supports(Class<?> cls) {
        return UserDetails.class.isAssignableFrom(cls);
    }
    @Override
    public void validate(Object obj, Errors errors) {
        UserDetails user = (UserDetails) obj;
        if (user.getUsername().trim().equals(""))
            errors.rejectValue("username", "obligatorio",
                    "Hace falta introducir un valor");

        if (user.getPassword().trim().equals(""))
            errors.rejectValue("password", "obligatoria",
                    "Hace falta introducir un valor");

    }
}

@Controller
public class LoginController {

    private UsuarioDao usuarioDao;
    private PromotorDao promotorDao;
    private ParticipanteDao participanteDao;

    @Autowired
    public void setUserDao(UsuarioDao usuarioDao) {
        this.usuarioDao = usuarioDao;
    }

    @Autowired
    public void setPromotorDao(PromotorDao promotorDao) {
        this.promotorDao = promotorDao;
    }

    @Autowired
    public void setParticipanteDao(ParticipanteDao participanteDao) {
        this.participanteDao = participanteDao;
    }

    @GetMapping("/login/promotor")
    public String loginPromotorForm(Model model, HttpSession session) {
        if (session.getAttribute("user") != null && ((UserDetails) session.getAttribute("user")).getTipoUsuario().equals("promotor")) {
            return "redirect:/promotor/index";  // El promotor ya ha iniciado sesión
        }
        model.addAttribute("user", new UserDetails());
        return "login"; // Página de login Promotor
    }

    @GetMapping("/login/participante")
    public String loginParticipanteForm(Model model, HttpSession session) {
        if (session.getAttribute("user") != null && ((UserDetails) session.getAttribute("user")).getTipoUsuario().equals("participante")) {
            return "redirect:/participante/index";  // El atleta ya ha iniciado sesión
        }
        model.addAttribute("user", new UserDetails());
        return "loginParticipante";  // Página de login Atleta
    }

    @PostMapping("/login")
    public String checkLogin(@ModelAttribute("user") UserDetails user,
                             BindingResult bindingResult, HttpSession session,
                             RedirectAttributes redirectAttributes) {
        UserValidator userValidator = new UserValidator();
        userValidator.validate(user, bindingResult);
        if (bindingResult.hasErrors()) {
            return "/index";
        }

        UserDetails loggedUser = usuarioDao.loadUserByUsername(user.getUsername(), user.getPassword());
        if (loggedUser == null) {
            bindingResult.rejectValue("password", "badpw", "Credenciales incorrectas");
            return "login";
        }

        session.setAttribute("user", loggedUser);

        if (loggedUser.getTipoUsuario().equals("promotor")) {
            String promotorDni = usuarioDao.getPromotorDniByUsername(loggedUser.getUsername());
            if (promotorDni != null) {
                Promotor promotor = promotorDao.getPromotor(promotorDni);
                if (promotor != null) {
                    session.setAttribute("promotor", promotor);
                    return "redirect:/promotor/index";  // Redirigir al menú de promotor
                } else {
                    session.invalidate();
                    redirectAttributes.addFlashAttribute("errorMessage", "No se encontró información del promotor.");
                    return "redirect:/login/promotor";
                }
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "No se encontró el DNI del promotor.");
                return "redirect:/login/promotor";
            }
        } else if (loggedUser.getTipoUsuario().equals("participante")) {
            String participanteDni = usuarioDao.getParticipanteDniByUsername(loggedUser.getUsername());
            if (participanteDni != null) {
                Participante participante = participanteDao.getParticipante(participanteDni);
                if (participante != null) {
                    session.setAttribute("participante", participante);
                    return "redirect:/participante/index";  // Redirigir al menú de atleta
                } else {
                    session.invalidate();
                    redirectAttributes.addFlashAttribute("errorMessage", "No se encontró información del participante.");
                    return "redirect:/login/participante";
                }
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "No se encontró el DNI del participante.");
                return "redirect:/login/participante";
            }
        } else {
            return "redirect:/";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();  //Cierra sesión
        redirectAttributes.addFlashAttribute("message", "Sesión cerrada correctamente.");
        return "redirect:/";
    }

}