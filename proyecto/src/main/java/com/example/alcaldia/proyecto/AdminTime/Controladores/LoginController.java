package com.example.alcaldia.proyecto.AdminTime.Controladores;


import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/login")
public class LoginController {

    @GetMapping
    public String index(Model model){
        model.addAttribute("comp", new Login());

        return "login";
    }

    @GetMapping("/MenuAdmin")
    public String menuAdmin(){
        return "redirect:/admin";
    }

    @GetMapping("/MenuManager")
    public String MenuManager(){

        return "redirect:/Manager";
    }
}
