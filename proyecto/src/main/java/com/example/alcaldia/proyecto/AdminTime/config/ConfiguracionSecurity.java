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
        System.out.println("Security.INi");
        httpSecurity.authorizeHttpRequests(auth->

          auth.requestMatchers("/login/**", "/crear", "/save").permitAll().anyRequest().authenticated()
        ).formLogin(form -> form.loginPage("/login")
                .successHandler(access)
                .failureUrl("/login"));
        System.out.println("Security");

        return  httpSecurity.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

}
