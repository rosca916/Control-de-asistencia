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

        usu.setIdUsuario(ros.getInt("idUsuario"));
        usu.setNombreCompleto(ros.getString("nombreCompleto"));
        usu.setCorreoElectronico(ros.getString("CorreoElectronico"));
        usu.setDepartamento(ros.getInt("idDepartamento"));
        usu.setRoles(ros.getInt("idRol"));
        usu.setRfid(ros.getString("rfid"));

        return usu;
    };
    @Override
    public Usuarios save(Usuarios user) {

      if(user.getIdUsuario() == 0) {
          String sql = "INSERT INTO usuarios(nombreCompleto, CorreoElectronico, idDepartamento,idRol,rfid) VALUES (?,?,?,?,?)";

          KeyHolder key = new GeneratedKeyHolder();
          jdbc.update(connection ->{

              PreparedStatement ps = connection.prepareStatement(sql, new String []{"id_usuario"});

              ps.setString(1, user.getNombreCompleto());
              ps.setString(2, user.getCorreoElectronico());
              ps.setInt(3, user.getDepartamento());
              ps.setInt(4,user.getRoles());
              ps.setString(5,user.getRfid());
              return ps;
          },key);
      }
      else {

          String sql = "UPDATE usuarios SET Nombrecompleto = ?, CorreoElectronico = ? where IdUsuarios = ? ";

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

    @Override
    public Optional<Usuarios> findByid(int idUsuario) {
    String sql = "SELECT * FROM usuarios WHERE idUsuario = ?";

          try{
              return Optional.ofNullable(jdbc.queryForObject(sql,rowMapper,idUsuario));

          }catch (EmptyResultDataAccessException e){

              return Optional.empty();
          }
    }


    @Override
    public List<Usuarios> findAll() {
        String sql = "SELECT * FROM usuarios";
        return jdbc.query(sql,rowMapper);
    }

    @Override
    public void deleteById(int idUser) {
    String sql = "DELETE FROM usuarios where idUsuario = ? ";
    String sql2 = "DELETE FROM control_entrada where id_usuario = ?";

    jdbc.update(sql2,idUser);
    jdbc.update(sql,idUser);

    }

}
