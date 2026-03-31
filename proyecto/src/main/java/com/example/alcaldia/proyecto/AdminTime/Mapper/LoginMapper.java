package com.example.alcaldia.proyecto.AdminTime.Mapper;

import com.example.alcaldia.proyecto.AdminTime.DTO.LoginDto;
import com.example.alcaldia.proyecto.AdminTime.clases.Login;

public class LoginMapper {

    public static LoginDto dto (Login login){

        LoginDto lo = new LoginDto();
        lo.setNombre(login.getNombreUsuarios());
        return lo;
    }
    public static Login lo (LoginDto dto){

        Login log = new Login();

        log.setNombreUsuarios(dto.getNombre());
        log.setContrasena(dto.getPassword());
        return log;
    }
}
