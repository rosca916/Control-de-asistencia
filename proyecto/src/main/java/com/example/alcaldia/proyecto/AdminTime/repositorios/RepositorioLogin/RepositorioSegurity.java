package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioLogin;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RepositorioSegurity implements IRepositorioSecurity{

    private final JdbcTemplate jdbc;

    RowMapper<Login> row = (row,num)->{

        Login log = new Login();

        log.setNombreUsuarios(row.getString("nombreUsuario"));
        log.setContrasena(row.getString("contrasena"));
        log.setTipoRol(row.getString("tipoRol"));

        return log;
    };

    @Override
    public Optional<Login> finId(String nombre) {
        String sql = "SELECT * FROM login WHERE nombreUsuario = ?";

        try{
            return Optional.ofNullable(jdbc.queryForObject(sql,row,nombre));

        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
