package com.example.alcaldia.proyecto.AdminTime.Controladores;

import com.example.alcaldia.proyecto.AdminTime.CreateExcel.ExcelTable;
import com.example.alcaldia.proyecto.AdminTime.CreateExcel.ReporteExcel;
import com.example.alcaldia.proyecto.AdminTime.clases.Guardarhorario;
import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoryAsistencia.InterfaceAsis;
import com.example.alcaldia.proyecto.AdminTime.repositorios.guardarHorario.GuardarHorarios;
import com.example.alcaldia.proyecto.AdminTime.services.ServiceRol.ServiceRol;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioDepar.ServiceDepar;
import com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario.ServiceUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class MenuManager {

    private final ServiceUsuario user;
    private final ServiceDepar depar;
    private final ServiceRol r;
    private final InterfaceAsis asis;
    private final GuardarHorarios horarios;

    @GetMapping("/ListUser")
    public String ListarEmpleadosOpe(Model model) {

        model.addAttribute("listUs", user.findAll());
        model.addAttribute("dep", depar.findAll());
        model.addAttribute("listRol", r.findAll());
        return "listarUsuarioManager";
    }

    @GetMapping("/listDepar")
    public String ListDepar(Model model,@RequestParam int depart){

        model.addAttribute("list",depar.list(depart));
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

        List<Map<String,Object>> lis = asis.consultaTodo();

        model.addAttribute("Newlis",lis);
        return "ReporteAsis";
    }
    @GetMapping("/buscar")
    public String BuscaReporte(Model model,@RequestParam String fecha, @RequestParam int idUser){
        System.out.println(fecha);
        System.out.println(idUser);
        model.addAttribute("Lisfech", asis.consultaPorfechaId(idUser,fecha));
        model.addAttribute("idUsuario", idUser);
        model.addAttribute("Fecha", fecha);
        return "ReporteAsis";
    }
    @GetMapping("/ExportExcel/{id}/{fecha}")
    public ResponseEntity<byte[]> crearExcel(@PathVariable int  id, @PathVariable String fecha) throws IOException {

        List<Map<String,Object>> list = asis.ExportExcel(id,fecha);
        ByteArrayInputStream archivo = ExcelTable.genererExcel(list);

        HttpHeaders http = new HttpHeaders();

        http.add("Content-Disposition","attachmen; filname= Reporte.xlsx");

        return ResponseEntity.ok().headers(http).contentType(MediaType.
                parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")).
                body(archivo.readAllBytes());
        }

        @GetMapping("/establecerHorario")
        public String establecerHorario(Model model){

            Optional<Guardarhorario> lis = horarios.findId(1);

            if(lis.isPresent()){
                model.addAttribute("horario", lis.get());
            }
            else{
                model.addAttribute("horario", new Guardarhorario());
            }

        return "Horarios";
        }
        @GetMapping("/guardarhorario")
        public String guardarHorario(@ModelAttribute Guardarhorario horario){

            System.out.println(horario.getHoraInicio());
            horarios.save(horario);

            return"redirect:/login/MenuManager";
        }

        @GetMapping("/generarReporte")
        public ResponseEntity<byte[]> ReportTodo (@RequestParam String mes) throws IOException {
            System.out.println(mes+" fecha reporte mes");
            List<Map<String,Object>> list = asis.generadorReporteTOdo(mes);
            System.out.println("Fecha hoy: " + list);
            ByteArrayInputStream archi = ReporteExcel.generadorDeReporte(list);

            HttpHeaders http = new HttpHeaders();

            http.add("Content-Disposition","attachmen; filname= Reporte.xlsx");

            return ResponseEntity.ok().headers(http).contentType(MediaType.
                            parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")).
                    body(archi.readAllBytes());
        }



}
