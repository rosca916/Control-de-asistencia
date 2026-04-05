package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioRol;

import com.example.alcaldia.proyecto.AdminTime.clases.Rol;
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
public class RepositoritoRolmpl implements RepositorioRol{

    private final JdbcTemplate jdbc;

    RowMapper<Rol> row = (row, num)->{

        Rol rol = new Rol();

        rol.setIdRol(row.getInt("idRol"));
        rol.setNombreRol(row.getString("nombreRol"));

        return rol;
    };

    KeyHolder key = new GeneratedKeyHolder();

    @Override
    public Rol save(Rol rol) {

        if(rol.getIdRol() == 0){

            String sql = "INSERT INTO usuarios (nombreRol) VALUES(?)";

            jdbc.update(connection->{

                PreparedStatement ps = connection.prepareStatement(sql,new String []{"idRol"});

                ps.setString(1, rol.getNombreRol());

                return ps;

            },key);
        }
        else{

            String sql = "UPDATE usuario SET nombreRol = ? WHERE idrol = ?";

            jdbc.update(connection->{

                PreparedStatement ps = connection.prepareStatement(sql);

                ps.setString(1,rol.getNombreRol());
                ps.setInt(2, rol.getIdRol());

                return ps;
            });
        }
        return rol;
    }

    @Override
    public Optional<Rol> findById(int idRol) {

        String sql ="SELECT * FROM roles WHERE idRol = ?";

        try{
            return Optional.ofNullable(jdbc.queryForObject(sql,row, idRol));

        }catch (EmptyResultDataAccessException e){

            return Optional.empty();
        }
    }

    @Override
    public List<Rol> findAll() {
       String sql = "SELECT * FROM roles";

       return jdbc.query(sql,row);
    }

    @Override
    public void deleteById(int idDelete) {
        String sql = "DROP FROM roles WHERE idRol = ?";
        jdbc.update(sql);
    }
}
