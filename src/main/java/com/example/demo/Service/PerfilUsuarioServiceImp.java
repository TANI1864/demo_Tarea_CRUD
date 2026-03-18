package com.example.demo.Service;

import com.example.demo.Model.PerfilUsuario;
import com.example.demo.Repository.PerfilUsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfilUsuarioServiceImp implements PerfilUsuarioService {

    private final PerfilUsuarioRepository repository;

    public PerfilUsuarioServiceImp(PerfilUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override//GET
    public List<PerfilUsuario> listar() {
        return repository.findAll();
        //SELECT * FROM perfil_usuario;
    }

    @Override//POST
    public PerfilUsuario guardar(PerfilUsuario perfilUsuario) {
        return repository.save(perfilUsuario);
        //INSERT INTO perfil_usuario (descripcion)
        //VALUES ('Administrador');
    }

    @Override//PUT
    public PerfilUsuario actualizar(Long id, PerfilUsuario perfilUsuario) {
        perfilUsuario.setId(id);
        //Busca el usuario existente del perfil para evitar DAÑOS
        repository.findById(id).ifPresent(p -> {
            if (p.getUsuario() != null) {
                perfilUsuario.setUsuario(p.getUsuario());
            }
        });
        return repository.save(perfilUsuario);
        //UPDATE perfil_usuario
        //SET descripcion = 'Usuario'
        //WHERE id = 1;
    }

    @Override//DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
        //DELETE FROM perfil_usuario
        //WHERE id = 1;
    }
}