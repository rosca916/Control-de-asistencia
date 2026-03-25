package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioUsuario;



import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;import java.util.List;
import java.util.Optional;


public interface RepositoriosUsuario {
    Usuarios save(Usuarios user);
    Optional<Usuarios> findByid(int idUsuario);
    List<Usuarios> findAll();
    void deleteById(int idUser);

}
