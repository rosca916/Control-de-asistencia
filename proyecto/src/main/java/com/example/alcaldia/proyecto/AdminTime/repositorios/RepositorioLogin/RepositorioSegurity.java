package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioLogin;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import org.springframework.jdbc.core.RowMapper;

import java.util.Optional;

public class RepositorioSegurity implements IRepositorioSecurity{

    RowMapper<Login> row = (row,num)->{

        Login log = new Login();

        log.setIdLogi(row.getInt(""));
    }

    @Override
    public Optional<Login> findId(int id) {
        return Optional.empty();
    }
}
