package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RepositoryAsis implements InterfaceAsis{

    private  final JdbcTemplate jdbc;

    RowMapper<Asistencia> row = (asis,num)->{

        Asistencia as = new Asistencia();

        as.setFecha_hora(asis.getTimestamp("fecha_hora").toLocalDateTime());
        as.setUser(asis.getInt("id_usuario"));
        return as;
    };

    @Override
    public Asistencia save(Asistencia asis) {

        String sql = " INSERT INTO control_entrada (fecha_hora, id_usuario) values(?,?)";

        jdbc.update(connection->{

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setTimestamp(1,Timestamp.valueOf(asis.getFecha_hora()));
            ps.setInt(2,asis.getUser());

            return ps;
        });
        return asis;
    }

    @Override
    public Optional<Asistencia> findid(int idAsis) {
        String sql = " SELECT * FROM control_entrada where fecha_hora = ?";

        try{
            return Optional.ofNullable( jdbc.queryForObject(sql,row,idAsis));
        }catch(EmptyResultDataAccessException e){
            return Optional.empty();
        }
    }

    @Override
    public List<Asistencia> findAll() {
        String sql = "SELECT * FROM control_entrada";
        return jdbc.query(sql,row);
    }

    @Override
    public void DeleteFindid(LocalDateTime date) {
        String sql = " DELETE FROM control_entrada where fecha_hora = ?";
        jdbc.update(sql, date);

    }
}
