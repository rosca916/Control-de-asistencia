package com.example.alcaldia.proyecto.AdminTime.Controladores;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin.Servicelogin;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class CrearUsuarioLogin {

    @Autowired
    private PasswordEncoder pass;

    private final Servicelogin serviLogin;



    @GetMapping("/crear")
    public String crear(Model model){
        System.out.println("entro al metodo");

        model.addAttribute("login", new Login());
        return "usuarionuevo";
    }

    @PostMapping("/save")
    public String crear(@ModelAttribute Login logi){

        System.out.println(logi.getNombreUsuarios());
        System.out.println(logi.getContrasena());
        System.out.println(logi.getTipoRol());

        if(logi.getNombreUsuarios() != null && logi.getContrasena() != null && logi.getTipoRol() != null) {

            Login log = new Login();

            log.setNombreUsuarios(logi.getNombreUsuarios());
            log.setContrasena(pass.encode(logi.getContrasena()));
            log.setTipoRol(logi.getTipoRol());

            serviLogin.save(log);

            return "redirect:/login/MenuAdmin";
        }
        return "redirect:/crear";

    }
    @GetMapping("/error")
    public String error(){

    return "error";
    }

}
