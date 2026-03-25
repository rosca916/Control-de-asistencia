package com.example.alcaldia.proyecto.AdminTime.Controladores;


import com.example.alcaldia.proyecto.AdminTime.clases.Comprovacion;
import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin.Servicelogin;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@Controller
@RequiredArgsConstructor
public  class UsuarioController {

    private final Servicelogin servi;

    @GetMapping("/login")
    public String index(Model model){
        model.addAttribute("com", new Comprovacion());

        return "login";
    }
    @GetMapping("/crear")
    public String crear(Model model){

        model.addAttribute("login", new Login());
        return "/usuarionuevo";
    }

    @PostMapping("/save")
    public String crear(@ModelAttribute Login login){

        if(login.getNombreCompleto() != null && login.getContrasena() != null && login.getTipoRol() != null) {


            servi.save(login);
            return "redirect:/login";
        }
    return "redirect:/crear";

    }
    @GetMapping("/comprovacion")
    public String comparacion(Model model, @ModelAttribute Login login) {

        List<Login> logi = servi.findAll();

        for (Login log : logi) {

            if (login.getNombreCompleto().equals(log.getNombreCompleto()) && login.getContrasena().equals(log.getContrasena())
                    && login.getTipoRol().equals("Admin")) {

                return "menuAdmin";

            } else {
                return "menuManager";
            }
        }

        return "redirect:/login";
    }

    @GetMapping("/opciones")
    public String opciones(@RequestParam String accion){

        if( "Crear usuario".equals(accion)){

            return "crearUsuario";
        }
        else if("listarUsuarios".equals(accion)){

            return "listarUsuario";
        } else if ("EliminarUsuario".equals(accion)) {

            return  "EliminarUsuario";
        }
        return accion;
    }
}
