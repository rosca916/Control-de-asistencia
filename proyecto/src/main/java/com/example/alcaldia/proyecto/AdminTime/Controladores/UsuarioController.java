package com.example.alcaldia.proyecto.AdminTime.Controladores;


import com.example.alcaldia.proyecto.AdminTime.clases.Comprovacion;
import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin.Servicelogin;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequiredArgsConstructor
public  class UsuarioController {

    private final Servicelogin serviLogin;

    private final ServiceUsuario user;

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


            serviLogin.save(login);
            return "redirect:/login";
        }
    return "redirect:/crear";

    }
    @GetMapping("/comprovacion")
    public String comparacion(Model model, @ModelAttribute Login login) {

        List<Login> logi = serviLogin.findAll();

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

        if( "crearUsuario".equals(accion)){

            return "crearUsuario";
        }
        else if("listarUsuarios".equals(accion)){

            return "listarUsuarios";
        }
        else if ("EliminarUsuario".equals(accion)) {

            return  "EliminarUsuario";
        }
        return accion;
    }

    @GetMapping("/listarUsuarios")
    public String ListaUsuario(Model model){

        model.addAttribute("listUser", user.findAll());
        return "listarUsuarios";
    }

    @PostMapping("/eliminar")
    public String Elimnar(@RequestParam int id){
        user.deleteById(id);
         return "redirect:/listarUsuarios";
    }

    @GetMapping("/MenuAdmin")
    public String menuAdmin(){
        return "menuAdmin";
    }
}
