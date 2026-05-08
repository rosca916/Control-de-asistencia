package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioDepar;

import com.example.alcaldia.proyecto.AdminTime.clases.Departamentos;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RepositorioDeparmpl implements RepositorioDepar{

    private final JdbcTemplate jdbc;

    KeyHolder key = new GeneratedKeyHolder();

    RowMapper<Departamentos> row = (row,num)->{

        Departamentos depar = new Departamentos();

        depar.setIdDepartamento(row.getInt("idDepartamento"));
        depar.setNombreDepar(row.getString("nombreDepar"));

        return depar;
    };

    @Override
    public Departamentos save(Departamentos depar) {

        if(depar.getIdDepartamento() == 0){

            String sql = "INSERT INTO departamentos (nombreDepar) VALUES(?)";

            jdbc.update(connection->{

                PreparedStatement ps = connection.prepareStatement(sql, new String[]{"idUsuario"});

                ps.setString(1, depar.getNombreDepar());

                return ps;
            },key);
        }
        else{

            String sql = "UPDATE departamentos SET nombreDepar = ? where idDepartamento = ?";

            jdbc.update(connection->{

                PreparedStatement ps = connection.prepareStatement(sql);

                ps.setString(1, depar.getNombreDepar());
                ps.setInt(2,depar.getIdDepartamento());

                return ps;
            });
        }
        return depar;
    }

    @Override
    public Optional<Departamentos> findById(int id) {

        String sql = "SELECT * FROM departamentos WHERE idDepartamento = ?";
        try{

           return Optional.ofNullable(jdbc.queryForObject(sql,row,id));

       }catch (EnumConstantNotPresentException e){

           return Optional.empty();
       }
    }

    @Override
    public List<Departamentos> findAll() {
        String sql  ="SELECT * FROM departamentos";

        return jdbc.query(sql,row);
    }

    @Override
    public void deleteById(int id) {
        String sql = "DROP FROM departamentos WHERE idDepartamento = ?";

        jdbc.update(sql);
    }
    @Override
    public List<Map<String,Object>> list(int id){

        String sql ="SELECT usuarios.idUsuario, usuarios.nombreCompleto, usuarios.correoElectronico, departamentos.nombreDepar,roles.nombreRol from usuarios\n" +
                "INNER JOIN departamentos on (usuarios.idDepartamento = departamentos.idDepartamento)\n" +
                "INNER JOIN roles on (usuarios.idRol = roles.idRol)\n" +
                "where departamentos.idDepartamento = ?";

        return jdbc.queryForList(sql,id);
    }
}
