package com.example.alcaldia.proyecto.AdminTime.Controladores;


import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import com.example.alcaldia.proyecto.AdminTime.config.ConfiguracionSecurity;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin.Servicelogin;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class LoginController {

    private final Servicelogin serviLogin;
    private final ConfiguracionSecurity security;

    @GetMapping("/login")
    public String index(Model model){
        model.addAttribute("comp", new Login());

        return "login";
    }

    @GetMapping("/crear")
    public String crear(Model model){

        model.addAttribute("login", new Login());
        return "usuarionuevo";
    }

    @PostMapping("/save")
    public String crear(@ModelAttribute Login logi, PasswordEncoder pass){

        if(logi.getNombreUsuarios() != null && logi.getContrasena() != null && logi.getTipoRol() != null) {

            Login log = new Login();

            log.setNombreUsuarios(logi.getNombreUsuarios());
            log.setContrasena(pass.encode(logi.getContrasena()));
            log.setTipoRol(logi.getTipoRol());

            serviLogin.save(log);

            return "redirect:/login";
        }
        return "redirect:/crear";

    }

//    @GetMapping("/comprovacion")
//    public String comparacion(Model model, @ModelAttribute Login login) {
//
//        List<Login> logi = serviLogin.findAll();
//
//        for (Login log : logi) {
//
//            if (log.getNombreUsuarios().equals(login.getNombreUsuarios()) && log.getContrasena().equals(login.getContrasena())) {
//
//                if("Admin".equals(log.getTipoRol())){
//                    return "menuAdmin";
//                }
//                else if("Manager".equals(log.getTipoRol())){
//                    return "menuManager";
//                }
//                else{
//                    model.addAttribute("error", "rol Incorrecto");
//                }
//            }
//        }
//
//        return "redirect:/login";
//    }


    @GetMapping("/comprovacion")
    public String comprovacion(Login logi){



    }



    @GetMapping("/MenuAdmin")
    public String menuAdmin(){
        return "menuAdmin";
    }


}
