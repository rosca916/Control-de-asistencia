package com.example.alcaldia.proyecto.AdminTime.repositorios.guardarHorario;

import com.example.alcaldia.proyecto.AdminTime.clases.Guardarhorario;

import java.util.Optional;

public interface GuardarHorarios {

    Guardarhorario save(Guardarhorario horario);
    Optional<Guardarhorario> findId(int id);
}
