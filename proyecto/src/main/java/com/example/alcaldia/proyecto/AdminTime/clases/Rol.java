package com.example.alcaldia.proyecto.AdminTime.clases;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Rol {


    private int idRol;

    private String nombreRol;


    private List<Usuarios> user;


}
