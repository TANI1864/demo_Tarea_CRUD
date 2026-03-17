package com.example.demo.Service;

import com.example.demo.Model.PerfilUsuario;
import java.util.List;

public interface PerfilUsuarioService {

    List<PerfilUsuario> listar();

    PerfilUsuario guardar(PerfilUsuario perfilUsuario);

    PerfilUsuario actualizar(Long id, PerfilUsuario perfilUsuario);

    void eliminar(Long id);
}
