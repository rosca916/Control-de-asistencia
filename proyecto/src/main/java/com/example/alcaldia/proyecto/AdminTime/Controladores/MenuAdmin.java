package com.example.alcaldia.proyecto.AdminTime.Controladores;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class MenuAdmin {

    @GetMapping("/menu")
    public String menu() {
        return "menuAdmin";
    }
}
