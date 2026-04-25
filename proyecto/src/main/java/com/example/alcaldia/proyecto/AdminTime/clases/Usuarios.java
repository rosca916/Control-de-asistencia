package com.example.alcaldia.proyecto.AdminTime.clases;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Usuarios {


    private int idUsuario;

    private String nombreCompleto;

    private String correoElectronico;

    private int cargo;

    private int roles;

    private LocalDateTime asis;

    private int departamento;

    private String rfid;

}