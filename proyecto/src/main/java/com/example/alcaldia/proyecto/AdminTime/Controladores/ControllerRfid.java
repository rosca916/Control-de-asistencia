package com.example.alcaldia.proyecto.AdminTime.Controladores;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;
import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia.InterfaceAsis;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;

import java.time.LocalDateTime;

public class ControllerRfid {

    ServiceUsuario user;

    InterfaceAsis a;
    public void guardarAsistencia(String uid){

        LocalDateTime fechaHora = LocalDateTime.now();



        for(Usuarios us : user.findAll()){

            if(uid.isEmpty() && uid.equals(us.getRfid())) {

                Asistencia asis = new Asistencia(fechaHora, us.getIdUsuario());
                a.save(asis);
            }
        }
    }
}
