package com.example.alcaldia.proyecto.AdminTime.Controladores;

import com.example.alcaldia.proyecto.AdminTime.Email.EnvioIngreso;
import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;
import com.example.alcaldia.proyecto.AdminTime.clases.Guardarhorario;
import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia.InterfaceAsis;
import com.example.alcaldia.proyecto.AdminTime.repositorios.guardarHorario.GuardarHorarios;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class ControllerRfid {
    @Autowired
    ServiceUsuario user;
    @Autowired
    InterfaceAsis a;

    @Autowired
    GuardarHorarios horarios;

    @Autowired
    EnvioIngreso envi;

    String estado = "";


    public void guardarAsistencia(String uid) throws Exception {

        Optional<Guardarhorario> hora = horarios.findId(1);
        Guardarhorario ho = hora.get();

        LocalTime horaEntrada = LocalTime.parse(ho.getHoraInicio());
        LocalTime horaReceso = LocalTime.parse(ho.getHoraReceso());
        LocalTime horaRegreso = LocalTime.parse(ho.getHoraRegreso());
        LocalTime horaSalida = LocalTime.parse(ho.getHoraSalida());

        System.out.println("Entro al sistema");
        LocalDateTime fechaHora = LocalDateTime.now();
        LocalTime time = fechaHora.toLocalTime();

        List<Usuarios> listUs = user.findAll();

        if(listUs.isEmpty()){
            System.out.println("Volvio al seguir..");
            return;
        }
        for(Usuarios U : listUs){

            System.out.println("asistencia" + U.getRfid());
            System.out.println("asistencia2" + uid);
            if(!uid.isEmpty() && uid.equals(U.getRfid())) {
                System.out.println("Tomo asistencia");

                if(time.isBefore(horaEntrada)){
                    estado = "Atiempo";
                }
                else if(time.isAfter(horaEntrada)){

                    estado="Tarde";
                }
                else if(time.isAfter(horaReceso)){
                    estado = "Receso";
                }
                else if(time.isBefore(horaRegreso)){
                    estado = "Atiempo";
                }
                else if(time.isAfter(horaRegreso)){
                    estado = "Tarde";
                }
                else if (time.equals(horaSalida) || time.isAfter(horaSalida)){

                    estado= "Salida";
                }

                Asistencia asis = new Asistencia(fechaHora, U.getIdUsuario(),estado);
                a.save(asis);
                envi.EnvioEmail(asis);
                return;
            }
            
        }
    }
}
