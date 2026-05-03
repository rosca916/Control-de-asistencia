package com.example.alcaldia.proyecto.AdminTime.clases;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Guardarhorario {

    int idHorario;
    String HoraInicio;
    String horaReceso;
    String horaRegreso;
    String horaSalida;
}
