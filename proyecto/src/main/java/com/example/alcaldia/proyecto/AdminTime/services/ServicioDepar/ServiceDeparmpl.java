package com.example.alcaldia.proyecto.AdminTime.services.ServicioDepar;

import com.example.alcaldia.proyecto.AdminTime.clases.Departamentos;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioDepar.RepositorioDepar;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServiceDeparmpl implements ServiceDepar{

    private final RepositorioDepar depart;
    @Override
    public Departamentos save(Departamentos depar){
        return depart.save(depar);
    }

    @Override
    public Optional<Departamentos> findById(int id) {
        return depart.findById(id);
    }

    @Override
    public List<Departamentos> findAll() {
        return depart.findAll();
    }

    @Override
    public void deleteById(int id) {
        depart.deleteById(id);
    }

    @Override
    public List<Map<String, Object>> list(int id) {
        return depart.list(id);
    }

}
