package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioUsuario;

import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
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
public class RepositoryUsuariompl implements RepositoriosUsuario {

    private final JdbcTemplate jdbc;


    private final RowMapper<Usuarios> rowMapper = (ros, num)->{

       Usuarios usu = new Usuarios();


        usu.setNombreCompleto(ros.getString("nombreCompleto"));
        usu.setCorreoElectronico(ros.getString("CorreoElectronico"));

        return usu;
    };
    @Override
    public Usuarios save(Usuarios user) {

      if(user.getIdUsuario() == 0) {
          String sql = "INSERT INTO Usuarios(nombre_completo, CorreoElectronico) VALUES (?,?)";

          KeyHolder key = new GeneratedKeyHolder();
          jdbc.update(connection ->{

              PreparedStatement ps = connection.prepareStatement(sql, new String []{"id_usuario"});

              ps.setString(1, user.getNombreCompleto());
              ps.setString(2, user.getCorreoElectronico());


              return ps;
          },key);
      }
      else {

          String sql = "UPDATE Usuarios SET Nombrecompleto = ?, CorreoElectronico = ? where IdUsuarios = ? ";

          jdbc.update(connection ->{

             PreparedStatement ps = connection.prepareStatement(sql);

             ps.setString(1, user.getNombreCompleto());
             ps.setString(2,user.getCorreoElectronico());
             ps.setInt(3, user.getIdUsuario());
             return ps;
          });

      }
      return user;
    }

//    @Override
//    public Optional<Usuarios> findByid(int idUsuario) {
//        String sql = "SELECT * FROM Usuarios WHERE IdUsuarios = ?";
//
//        List<Usuarios> user = jdbc.query(sql,rowMapper, idUsuario);
//
//        return user.stream().findFirst();
//    }
    @Override
    public Optional<Usuarios> findByid(int idUsuario) {
    String sql = "SELECT * FROM Usuarios WHERE IdUsuarios = ?";

          try{
              return Optional.ofNullable(jdbc.queryForObject(sql,rowMapper,idUsuario));

          }catch (EmptyResultDataAccessException e){

              return Optional.empty();
          }
    }


    @Override
    public List<Usuarios> findAll() {
        String sql = "SELECT * FROM Usuarios";
        return jdbc.query(sql,rowMapper);
    }

    @Override
    public void deleteById(int idUser) {
    String sql = "DELETE FROM Usuarios where idUsuario = ? ";

    jdbc.update(sql,idUser);

    }

}
