package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoriosCargo;

import com.example.alcaldia.proyecto.AdminTime.clases.Cargos;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RepositorioCargosmpl implements RepositorioCargo{

    private final JdbcTemplate jdbc;

    RowMapper<Cargos> row = (rows,num)->{

        Cargos cargo = new Cargos();

        cargo.setNombreCargo(rows.getString("nombreCargo"));

        return cargo;
    };

    @Override
    public Cargos save(Cargos cargo) {
        if(cargo.getIdCargo() == 0){

            String sql = "INSERT INTO cargos (nombreCargo) VALUES(?)";

            jdbc.update(connetion->{

                PreparedStatement ps = connetion.prepareStatement(sql);

                ps.setString(1,cargo.getNombreCargo());

                return ps;
            });
        }
        else{
            String sql = "UPDATE cargos SET nombreRol = ? WHERE idcargo =?";

            jdbc.update(connetion->{

                PreparedStatement ps = connetion.prepareStatement(sql);

                ps.setString(1, cargo.getNombreCargo());
                ps.setInt(2,cargo.getIdCargo());

                return ps;
            });
        }
        return cargo;
    }

    @Override
    public Optional<Cargos> findByID(int id) {
        String sql = "SELECT * FROM cargos WHERE idcargo = ?";

        try {
            return Optional.ofNullable(jdbc.queryForObject(sql, row, id));
        }catch (EmptyResultDataAccessException e){
            return Optional.empty();
        }
    }

    @Override
    public List<Cargos> findAll() {
        String sql = "SELECT * FROM cargos";

        return jdbc.query(sql,row);
    }

    @Override
    public void deleteById(int id) {

        String sql = "DROP FROM cargos WHERE idCargo = ? ";
        jdbc.update(sql,id);
    }
}
