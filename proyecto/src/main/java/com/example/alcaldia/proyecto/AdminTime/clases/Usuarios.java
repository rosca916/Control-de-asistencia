package com.example.alcaldia.proyecto.AdminTime.clases;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Usuarios {


    private int IdUsuario;

    private String nombreCompleto;

    private String correoElectronico;


    private int cargo;

    private int rol;

    private List<Asistencia> asis;

    private int depar;

}