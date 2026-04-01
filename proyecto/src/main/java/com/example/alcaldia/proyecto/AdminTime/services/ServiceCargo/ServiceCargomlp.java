package com.example.alcaldia.proyecto.AdminTime.services.ServiceCargo;

import com.example.alcaldia.proyecto.AdminTime.clases.Cargos;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoriosCargo.RepositorioCargo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServiceCargomlp implements ServiceCargo{

    private final RepositorioCargo car;

    @Override
    public Cargos save(Cargos cargo) {
        return car.save(cargo);
    }

    @Override
    public Optional<Cargos> findByID(int id) {
        return car.findByID(id);
    }

    @Override
    public List<Cargos> findAll() {
        return car.findAll();
    }

    @Override
    public void deleteById(int id) {
        car.deleteById(id);
    }
}
