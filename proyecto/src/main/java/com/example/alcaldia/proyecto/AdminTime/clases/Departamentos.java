package com.example.alcaldia.proyecto.AdminTime.clases;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Departamentos {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int idDepartamento;
    @Basic
    private String nombreDepar;

    @OneToOne(mappedBy = "depar")
    private Usuarios user;


}
