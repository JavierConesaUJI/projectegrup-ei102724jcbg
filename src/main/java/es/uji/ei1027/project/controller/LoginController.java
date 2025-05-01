package es.uji.ei1027.project.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import es.uji.ei1027.project.dao.UserDao;
import es.uji.ei1027.project.model.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;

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

    private UserDao userDao;

    @Autowired
    @Qualifier("jdbcUsuarioDao")
    public void setUserDao(UserDao userDao) {this.userDao = userDao;}


    @GetMapping("/login") // Mapeo a la raíz para mostrar el formulario de login
    public String loginForm(Model model) {
        model.addAttribute("user", new UserDetails());
        System.out.println("Cargando formulario de login...");
        return "login"; // Usa un formulario de login genérico (login.html)
    }

    @PostMapping("/login") // Mapeo a la raíz para procesar el login
    public String checkLogin(@ModelAttribute("user") UserDetails user,
                             BindingResult bindingResult, HttpSession session) {
        // Validación de campos vacíos
        UserValidator userValidator = new UserValidator();
        userValidator.validate(user, bindingResult);
        if (bindingResult.hasErrors()) {
            return "login";
        }

        // Verificación en la base de datos
        UserDetails loggedUser = userDao.loadUserByUsername(user.getUsername(), user.getPassword());
        if (loggedUser == null) {
            bindingResult.rejectValue("password", "badpw", "Credenciales incorrectas");
            return "login";
        }

        // Guardar usuario en sesión
        session.setAttribute("user", loggedUser);

        // Redirigir según el tipo de usuario
        if (loggedUser.getTipoUsuario().equals("promotor")) {
            return "redirect:/promotor/index";
        } else if (loggedUser.getTipoUsuario().equals("participante")) {
            return "redirect:/participante/index";
        } else {
            // Manejar otros tipos de usuarios o un caso por defecto
            return "redirect:/"; // Redirigir a la página principal por defecto
        }
    }

}


