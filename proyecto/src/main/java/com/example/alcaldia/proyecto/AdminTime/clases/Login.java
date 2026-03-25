package com.example.alcaldia.proyecto.AdminTime.clases;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Login {


    private int idLogi;
    private String nombreCompleto;
    private String contrasena;
    private String tipoRol;
}
