package com.example.alcaldia.proyecto.AdminTime.Controladores;


import com.example.alcaldia.proyecto.AdminTime.Email.ServiceEmail;
import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.services.ServiceRol.ServiceRol;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioDepar.ServiceDepar;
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
public  class MenuAdminController {

    private final ServiceUsuario users;
    private final ServiceDepar depar;
    private final ServiceRol rol;


    @GetMapping("/opciones")
    public String opciones(@RequestParam String accion, Model model){

        System.out.println(accion);
        if("crearUsuario".equals(accion)){
            model.addAttribute("us",new Usuarios());
            model.addAttribute("departamen", depar.findAll());
            model.addAttribute("role", rol.findAll());
            return "crearUsuario";

        }
        else if("listarUsuarios".equals(accion)){

            return "redirect:/listarUsuarios";
        }
        else if("crear".equals(accion)){
             model.addAttribute("login", new Login());

            return "usuarionuevo";
        }

        return "redirect:/MenuAdmin";
    }

    @GetMapping("/listarUsuarios")
    public String ListaUsuario(Model model){

        List<Usuarios> user = users.findAll();

        model.addAttribute("User", user);
        model.addAttribute("ListDepar", depar.findAll());
        model.addAttribute("listRol", rol.findAll());
        return "listarUsuarios";
    }

    @PostMapping("/eliminar")
    public String Elimnar(@RequestParam int id){
        users.deleteById(id);
         return "redirect:/listarUsuarios";
    }


    @PostMapping("/crearUsuario")
    public String crearUsuario(Model model,@ModelAttribute("us") Usuarios user) throws Exception {
        ServiceEmail server = new ServiceEmail();

        if(!user.getNombreCompleto().isEmpty()) {
           users.save(user);
//           server.EnvioEmail(user);
           return "redirect:/login/MenuAdmin";
       }
       else {
           model.addAttribute("UsuarioValido", "Ingresa un usuario valido ");
            return  "crearUsuario";
       }
    }

    public static String rfid(String iud){
        System.out.println(iud);
        return "lecto";
    }
}
