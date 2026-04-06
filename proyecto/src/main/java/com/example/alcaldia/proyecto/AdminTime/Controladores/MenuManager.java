package com.example.alcaldia.proyecto.AdminTime.Controladores;

import com.example.alcaldia.proyecto.AdminTime.services.ServicioDepar.ServiceDepar;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MenuManager {

    private final ServiceUsuario user;
    private final ServiceDepar depar;

    @GetMapping("/ListUser")
    public String ListarEmpleadosOpe(Model model) {

        model.addAttribute("listUs", user.findAll());
        model.addAttribute("dep", depar.findAll());
        return "listarUsuarioManager";
    }

    @GetMapping("/listDepar")
    public String ListDepar(Model model,@RequestParam int depart){
        System.out.println(depart);
        model.addAttribute("iden", depart);
        model.addAttribute("depar",depar.findAll());
        model.addAttribute("us", user.findAll());

        return "listDepar";

    }
    @GetMapping("/listUsers/{id}")
    public String ListUserManager(Model model,@PathVariable int id){
         model.addAttribute("list", user.findByid(id));
        return "ListUsers";
    }


}
