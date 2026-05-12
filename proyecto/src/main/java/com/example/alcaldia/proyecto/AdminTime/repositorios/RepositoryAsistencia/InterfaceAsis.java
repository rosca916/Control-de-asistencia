package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface InterfaceAsis {

    Asistencia save(Asistencia asis);
    Optional<Asistencia> findid(LocalDate idAsis);
    List<Asistencia> findAll();
    void DeleteFindid( LocalDate idAsis);
    List<Map<String,Object>> ExportExcel (int id, String fecha);
    List<Map<String,Object>> consultaTodo ();
    List<Map<String,Object>> consultaPorfechaId (String id, String fecha);
    List<Map<String, Object>> generadorReporteTOdo(String fecha);

}
