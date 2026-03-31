package com.example.alcaldia.proyecto.AdminTime.config;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin.Servicelogin;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class ConfiguracionSecurity {

    private final Servicelogin serve;

    @Bean
    public SecurityFilterChain segurity(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.authorizeHttpRequests(auth->

          auth.requestMatchers("/login").permitAll().anyRequest().authenticated()
        ).formLogin(form -> form.loginPage("/login")
                .defaultSuccessUrl("/MenuAdmin",true).failureUrl("/login"));

        return  httpSecurity.build();
    }

    public UserDetailsService segurity(PasswordEncoder pass, Login login){

        Login user = User.withUsername(login.getNombreUsuarios())
                .password(pass.encode(login.getContrasena()))
                .roles(login.getTipoRol()).build();

        return serve.save(user);
    }

}
