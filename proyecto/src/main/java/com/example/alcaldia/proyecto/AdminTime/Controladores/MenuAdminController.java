package com.example.alcaldia.proyecto.AdminTime.Controladores;


import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.services.ServiceCargo.ServiceCargo;
import com.example.alcaldia.proyecto.AdminTime.services.ServiceRol.ServiceRol;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioDepar.ServiceDepar;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequiredArgsConstructor
public  class MenuAdminController {

    private final ServiceUsuario users;
    private final ServiceDepar depar;
    private final ServiceRol rol;
    private final ServiceCargo carg;

    @GetMapping("/opciones")
    public String opciones(@RequestParam String accion, Model model){

        System.out.println(accion);
        if( "crearUsuario".equals(accion)){
            model.addAttribute("us",new Usuarios());
            model.addAttribute("departamento", depar.findAll());
            model.addAttribute("rol", rol.findAll());
//            model.addAttribute("cargo", carg.findAll());


            return "crearUsuario";
        }
        else if("listarUsuarios".equals(accion)){

            return "listarUsuarios";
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


    @PostMapping("/crearUsuario")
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
