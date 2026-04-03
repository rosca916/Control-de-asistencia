package com.example.alcaldia.proyecto.AdminTime.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class ConfiguracionSecurity  {

    private final AccesoRol access;

    @Bean
    public SecurityFilterChain segurity(HttpSecurity httpSecurity) throws Exception {

        httpSecurity.authorizeHttpRequests(auth->

//          auth.requestMatchers("/login/**", "/crear", "/save").permitAll().anyRequest().authenticated()
                auth.requestMatchers("/login/**","/crear", "/save", "/opciones/**").permitAll().requestMatchers("/admin/**")
                        .hasRole("Admin").requestMatchers("/Manager/**").hasRole("Manager")
                        .anyRequest().authenticated()
        ).formLogin(form -> form.loginPage("/login")
                .usernameParameter("nombreUsuario")
                .passwordParameter("contrasena")
                .loginProcessingUrl("/login")
                .successHandler(access)
                .failureUrl("/login"));


        return  httpSecurity.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }
}
