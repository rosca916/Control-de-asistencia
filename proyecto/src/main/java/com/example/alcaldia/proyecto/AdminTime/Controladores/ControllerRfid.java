package com.example.alcaldia.proyecto.AdminTime.Controladores;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;
import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia.InterfaceAsis;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class ControllerRfid {
    @Autowired
    ServiceUsuario user;
    @Autowired
    InterfaceAsis a;
    public void guardarAsistencia(String uid){

        System.out.println("Entro al sistema");
        LocalDateTime fechaHora = LocalDateTime.now();

        List<Usuarios> listUs = user.findAll();

        if(listUs.isEmpty()){
            System.out.println("Volvio al seguir..");
            return;
        }
        for(Usuarios U : listUs){

            if(!uid.isEmpty() && U.getRfid().equals(uid)) {
                System.out.println("Tomo asistencia");
                Asistencia asis = new Asistencia(fechaHora, U.getIdUsuario());
                a.save(asis);
                return;
            }
            return;
        }
    }
}
