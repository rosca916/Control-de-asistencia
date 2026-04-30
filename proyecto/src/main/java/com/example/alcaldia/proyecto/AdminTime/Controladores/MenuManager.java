package com.example.alcaldia.proyecto.AdminTime.Controladores;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;
import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia.InterfaceAsis;
import com.example.alcaldia.proyecto.AdminTime.services.ServiceRol.ServiceRol;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioDepar.ServiceDepar;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class MenuManager {

    private final ServiceUsuario user;
    private final ServiceDepar depar;
    private final ServiceRol r;
    private final InterfaceAsis asis;
    private final ListableBeanFactory listableBeanFactory;

    @GetMapping("/ListUser")
    public String ListarEmpleadosOpe(Model model) {

        model.addAttribute("listUs", user.findAll());
        model.addAttribute("dep", depar.findAll());
        model.addAttribute("listRol", r.findAll());
        return "listarUsuarioManager";
    }

    @GetMapping("/listDepar")
    public String ListDepar(Model model,@RequestParam int depart){
        System.out.println(depart);
        model.addAttribute("iden", depart);
        model.addAttribute("depar",depar.findAll());
        model.addAttribute("us", user.findAll());

        return "listDepar";

    }
    @GetMapping("/listUsers")
    public String ListUserManager(Model model,@RequestParam int id){

        Usuarios us = user.findByid(id).orElseThrow(
                ()-> new RuntimeException("No encontrado"));
        model.addAttribute("obj", us);
        model.addAttribute("de", depar.findAll());
        model.addAttribute("ro", r.findAll());
        return "ListUsers";
    }
    @GetMapping("/reporte")
    public String reporte(Model model){

        model.addAttribute("listAsis", asis.findAll());
        model.addAttribute("listUser", user.findAll());
        return "ReporteAsis";
    }
    @GetMapping("/buscar")
    public String BuscaReporte(Model model,@RequestParam LocalDate fecha, @RequestParam int idUser){
        System.out.println(fecha);
        System.out.println(idUser);

        List<Asistencia> listA = asis.findAll();
        List<Asistencia> nueva= new ArrayList<>();
        model.addAttribute("lisUser", user.findAll());

        for (Asistencia a : listA){

            if(fecha.equals(a.getFecha_hora().toLocalDate())
                    && idUser == a.getUser()){
                nueva.add(a);
            }
        }
        model.addAttribute("nuevaList", nueva);

        return "ReporteAsis";
    }

//    public ResponseEntity<byte[]> crearExcel(){
//
//
//        }


}
