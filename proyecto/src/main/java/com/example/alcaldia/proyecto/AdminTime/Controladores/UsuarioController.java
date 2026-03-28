package com.example.alcaldia.proyecto.AdminTime.Controladores;


import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioDepar.ServiceDepar;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin.Servicelogin;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;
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

    private final Servicelogin serviLogin;

    private final ServiceUsuario users;
    private final ServiceDepar depar;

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
    public String crear(@ModelAttribute Login login){

        if(login.getNombreUsuarios() != null && login.getContrasena() != null && login.getTipoRol() != null) {

            serviLogin.save(login);
            return "redirect:/login";
        }
    return "redirect:/crear";

    }
    @GetMapping("/comprovacion")
    public String comparacion(Model model, @ModelAttribute Login login) {

        List<Login> logi = serviLogin.findAll();

        for (Login log : logi) {

            if (log.getNombreUsuarios().equals(login.getNombreUsuarios()) && log.getContrasena().equals(login.getContrasena())) {

               if("Admin".equals(log.getTipoRol())){
                   return "menuAdmin";
               }
               else if("Manager".equals(log.getTipoRol())){
                   return "menuManager";
               }
               else{
                   model.addAttribute("error", "rol Incorrecto");
               }
            }
        }

        return "redirect:/login";
    }

    @GetMapping("/opciones")
    public String opciones(@RequestParam String accion, Model model){

        if( "crearUsuario".equals(accion)){
            model.addAttribute("us",new Usuarios());
            model.addAttribute("departamento", depar.findAll());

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

        model.addAttribute("listUser", users.findAll());
        return "listarUsuarios";
    }

    @PostMapping("/eliminar")
    public String Elimnar(@RequestParam int id){
        users.deleteById(id);
         return "redirect:/listarUsuarios";
    }

    @GetMapping("/MenuAdmin")
    public String menuAdmin(){
        return "menuAdmin";
    }

    @GetMapping("/crearUsuario")
    public String crearUsuario(Model model, Usuarios user){

       if(user != null) {
           users.save(user);
       }
       else {
           model.addAttribute("UsuarioValido", "Ingresa un usuario valido ");
            return  "crearUsuario";
       }

       return "redirect:/MenuAdmin";
    }
}
