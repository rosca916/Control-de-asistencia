package com.example.alcaldia.proyecto.AdminTime.clases;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asistencia {


    private int IdAsistenical;

    private ZonedDateTime fecha_hora;

    private List<Usuarios> user;


}
