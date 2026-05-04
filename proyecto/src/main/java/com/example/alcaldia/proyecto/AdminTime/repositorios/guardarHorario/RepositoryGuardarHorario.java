package com.example.alcaldia.proyecto.AdminTime.repositorios.guardarHorario;

import com.example.alcaldia.proyecto.AdminTime.clases.Guardarhorario;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.Optional;
@Repository
@RequiredArgsConstructor
public class RepositoryGuardarHorario implements GuardarHorarios {

    private final JdbcTemplate jdbc;

    RowMapper<Guardarhorario> row = (resul, num)->{

        Guardarhorario horario = new Guardarhorario();
        horario.setIdHorario(resul.getInt("idFecha"));
        horario.setHoraInicio(resul.getString("horaInicio"));
        horario.setHoraReceso(resul.getString("horareceso"));
        horario.setHoraRegreso(resul.getString("horaRegreso"));
        horario.setHoraSalida(resul.getString("horaSalida"));
        return horario;
    };
    @Override
    public Guardarhorario save(Guardarhorario horario) {

        String sql ="UPDATE guardarhorario SET horaInicio = ?, horaReceso = ?, horaRegreso = ?, horaSalida = ? where idFecha = ? ";

            jdbc.update(connection->{

                PreparedStatement ps = connection.prepareStatement(sql);

                ps.setString(1, horario.getHoraInicio());
                ps.setString(2, horario.getHoraReceso());
                ps.setString(3, horario.getHoraRegreso());
                ps.setString(4,horario.getHoraSalida());
                ps.setInt(5,1);

                return ps;

            });
        return null;
    }

    @Override
    public Optional<Guardarhorario> findId(int id) {

        String sql = "SELECT * FROM guardarhorario WHERE idFecha = ?";

        try{

            return Optional.ofNullable(jdbc.queryForObject(sql,row,id));
        }catch (EnumConstantNotPresentException e){

            return Optional.empty();
        }
    }
}
