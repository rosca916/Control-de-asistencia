package com.example.alcaldia.proyecto.AdminTime.services.ServicioDepar;

import com.example.alcaldia.proyecto.AdminTime.clases.Departamentos;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioDepar.RepositorioDepar;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServiceDeparmpl implements ServiceDepar{

    private final RepositorioDepar depar;
    @Override
    public Departamentos save(Departamentos depaer) {
        return null;
    }

    @Override
    public Optional<Departamentos> findById(int id) {
        return Optional.empty();
    }

    @Override
    public List<Departamentos> findAll() {
        return List.of();
    }

    @Override
    public void deleteById(int id) {

    }
}
