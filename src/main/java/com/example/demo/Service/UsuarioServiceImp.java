package com.example.demo.Service;

import com.example.demo.Model.Usuario;
import com.example.demo.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImp implements UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioServiceImp(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override//GET
    public List<Usuario> listar() {
        return repository.findAll();
        //-- findAll
        //SELECT * FROM usuario;
        //
        //-- findById
        //SELECT * FROM usuario WHERE id = 1;
    }

    @Override//POST
    public Usuario guardar(Usuario usuario) {
        // Vincula el perfil al usuario antes de guardar
        if (usuario.getPerfil() != null) {
            usuario.getPerfil().setUsuario(usuario);
        }
        return repository.save(usuario);
        //INSERT INTO usuario (nombre, correo)
        //VALUES ('Tania', 'tania@gmail.com');
    }

    @Override//PUT
    public Usuario actualizar(Long id, Usuario usuario) {
        usuario.setId(id);
        // Vincula el perfil al usuario antes de actualizar
        if (usuario.getPerfil() != null) {
            usuario.getPerfil().setUsuario(usuario);
            // Asigna el id del perfil existente para evitar conflicto
            repository.findById(id).ifPresent(u -> {
                if (u.getPerfil() != null) {
                    usuario.getPerfil().setId(u.getPerfil().getId());
                }
            });
        }
        return repository.save(usuario);
        //UPDATE usuario
        //SET nombre = 'Juan Perez',
        //    correo = 'juan@gmail.com'
        //WHERE id = 1;
    }

    @Override//DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
        //DELETE FROM usuario
        //WHERE id = 1;
    }
}