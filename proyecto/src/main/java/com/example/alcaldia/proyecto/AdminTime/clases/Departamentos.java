package com.example.alcaldia.proyecto.AdminTime.clases;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Departamentos {


    private int idDepartamento;
    private String nombreDepar;
    private int user;
    private int rol;

}
