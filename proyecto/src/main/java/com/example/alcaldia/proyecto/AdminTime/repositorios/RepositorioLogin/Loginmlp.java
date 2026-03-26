package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioLogin;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class Loginmlp implements RepositorioLogin {

    private final JdbcTemplate jdbc;

    RowMapper<Login> row = (row,num)->{

    Login lo = new Login();

    lo.setNombreUsuarios(row.getString("nombreUsuario"));
    lo.setContrasena(row.getString("contrasena"));
    lo.setTipoRol(row.getString("tipoRol"));
    return lo;

    };
    @Override
    public Login save(Login login) {

        if(login.getIdLogi() == 0) {
            String sql = "INSERT INTO login (nombreUsuario, contrasena, tipoRol) VALUE(?,?,?)";

            KeyHolder key = new GeneratedKeyHolder();

            jdbc.update(connection->{

                PreparedStatement ps = connection.prepareStatement(sql, new String []{"idlogin"});

                ps.setString(1, login.getNombreUsuarios());
                ps.setString(2, login.getContrasena());
                ps.setString(3, login.getTipoRol());

                return ps;
            },key);

        }
        else{

            String sql = "UPDATE login SET nombreUsuario = ?, contrasena = ?, tipoRol = ? WHERE idlogin = ?";

            jdbc.update(connection ->{

                PreparedStatement ps = connection.prepareStatement(sql);

                ps.setString(1,login.getNombreUsuarios());
                ps.setString(2 ,login.getContrasena());
                ps.setString(3, login.getTipoRol());
                ps.setInt(4, login.getIdLogi());

                return ps;
            });

        }
        return login;
    }

    @Override
    public Optional<Login> finById(int id) {
        String sql ="SELECT * FROM login WHERE idLogin = ?";
        try{
            return Optional.ofNullable(jdbc.queryForObject(sql,row, id));
        }catch (EmptyResultDataAccessException e){

            return Optional.empty();
        }
    }

    @Override
    public List<Login> findAll() {
       String sql = "SELECT * FROM login";
        return jdbc.query(sql,row);
    }

    @Override
    public void DeleteById(int id) {

        String sql = "DROP FROM login WHERE idLogin = ?";

        jdbc.update(sql,id);
    }
}
