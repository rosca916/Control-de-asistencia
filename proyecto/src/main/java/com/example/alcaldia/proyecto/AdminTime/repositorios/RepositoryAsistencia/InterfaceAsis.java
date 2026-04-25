package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface InterfaceAsis {

    Asistencia save(Asistencia asis);
    Optional<Asistencia> findid(int idAsis);
    List<Asistencia> findAll();
    void DeleteFindid( LocalDateTime idAsis);

}
