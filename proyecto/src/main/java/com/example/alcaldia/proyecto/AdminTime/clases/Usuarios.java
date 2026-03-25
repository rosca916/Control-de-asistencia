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


    private Cargos cargo;

    private Rol rol;

    private List<Asistencia> asis;

    private Departamentos depar;

}