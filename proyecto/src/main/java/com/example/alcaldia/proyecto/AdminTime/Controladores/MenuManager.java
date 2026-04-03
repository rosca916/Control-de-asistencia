package com.example.alcaldia.proyecto.AdminTime.Controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/Manager")
public class MenuManager {

    public String menuManger(){
        return  "menuManager";
    }
}
