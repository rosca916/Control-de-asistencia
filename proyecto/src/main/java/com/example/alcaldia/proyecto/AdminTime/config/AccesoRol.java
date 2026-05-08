package com.example.alcaldia.proyecto.AdminTime.config;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AccesoRol implements AuthenticationSuccessHandler {


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {


        var auntidad = authentication.getAuthorities();

        for(var user : auntidad){

            if(user.getAuthority().equals("ROLE_Admin")){
                response.sendRedirect("/login/MenuAdmin");
                return;
            }
            else if(user.getAuthority().equals("ROLE_Manager")){
                response.sendRedirect("/login/MenuManager");
                return;
            }

        }
        response.sendRedirect("/login");

    }
}
