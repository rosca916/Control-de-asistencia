package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RepositoryAsis implements InterfaceAsis{

    private  final JdbcTemplate jdbc;

    RowMapper<Asistencia> row = (asis,num)->{

        Asistencia as = new Asistencia();

        as.setFecha_hora(asis.getTimestamp("fecha_hora").toLocalDateTime());
        as.setUser(asis.getInt("id_usuario"));
        as.setEstado(asis.getString("estado"));
        return as;
    };

    @Override
    public Asistencia save(Asistencia asis) {
        System.out.println("asistencia " + asis.getEstado());

        String sql = " INSERT INTO control_entrada (fecha_hora, id_usuario,estado) values(?,?,?)";

        jdbc.update(connection->{

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setTimestamp(1,Timestamp.valueOf(asis.getFecha_hora()));
            ps.setInt(2,asis.getUser());
            ps.setString(3, asis.getEstado());

            return ps;
        });
        return asis;
    }

    @Override
    public Optional<Asistencia> findid(LocalDate idAsis) {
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
    public void DeleteFindid(LocalDate date) {
        String sql = " DELETE FROM control_entrada where fecha_hora = ?";
        jdbc.update(sql, date);

    }
    @Override
    public List<Map<String,Object>> ExportExcel(int id, String fecha){
        String sql = "SELECT usuarios.idUsuario, usuarios.nombreCompleto, usuarios.correoElectronico," +
                " departamentos.nombreDepar,\n" +
                "roles.nombreRol, control_entrada.fecha_hora, control_entrada.estado from usuarios \n" +
                "INNER JOIN departamentos on (departamentos.idDepartamento = usuarios.idDepartamento)\n" +
                "INNER JOIN roles on (usuarios.idRol = roles.idRol)\n" +
                "INNER JOIN control_entrada on (control_entrada.id_usuario = usuarios.idUsuario)\n" +
                "WHERE usuarios.idUsuario = ? AND date(control_entrada.fecha_hora) = ?;";

         List<Map<String,Object>> lis = jdbc.queryForList(sql,id,fecha);

         return lis;
    }
    @Override
    public List<Map<String,Object>> consultaTodo (){
        String sql = "SELECT usuarios.idUsuario, usuarios.nombreCompleto, usuarios.correoElectronico,\n" +
                "departamentos.nombreDepar,roles.nombreRol, control_entrada.fecha_hora,control_entrada.estado " +
                "from usuarios\n" +
                "INNER JOIN control_entrada on (control_entrada.id_usuario = usuarios.idUsuario)\n" +
                "INNER JOIN departamentos on (departamentos.idDepartamento = usuarios.idDepartamento)\n" +
                "INNER JOIN roles on (roles.idRol = usuarios.idRol)";

        return jdbc.queryForList(sql);
    }
    @Override
    public List<Map<String,Object>> consultaPorfechaId(String id, String fecha){
        String sql = "SELECT usuarios.idUsuario, usuarios.nombreCompleto, usuarios.correoElectronico,\n" +
                "departamentos.nombreDepar,roles.nombreRol, control_entrada.fecha_hora, control_entrada.estado " +
                " from usuarios\n" +
                "INNER JOIN control_entrada on (control_entrada.id_usuario = usuarios.idUsuario)\n" +
                "INNER JOIN departamentos on (departamentos.idDepartamento = usuarios.idDepartamento)\n" +
                "INNER JOIN roles on (roles.idRol = usuarios.idRol)\n" +
                "WHERE usuarios.idUsuario = ? AND date(control_entrada.fecha_hora) = ?;";

        return jdbc.queryForList(sql,id,fecha);

    }

    @Override
    public List<Map<String, Object>> generadorReporteTOdo(String fecha) {
        String sql = "select usuarios.idUsuario, usuarios.nombreCompleto,usuarios.correoElectronico, \n" +
                "departamentos.nombreDepar, roles.nombreRol,control_entrada.fecha_hora,control_entrada.estado from usuarios\n" +
                "inner join departamentos on (usuarios.idDepartamento = departamentos.idDepartamento)\n" +
                "INNER JOIN control_entrada on ( usuarios.idUsuario = control_entrada.id_usuario)\n" +
                "inner join roles on ( usuarios.idRol = roles.idRol)\n" +
                "where date(control_entrada.fecha_hora) LIKE CONCAT(?,'%')";

        return jdbc.queryForList(sql,fecha);
    }


}
