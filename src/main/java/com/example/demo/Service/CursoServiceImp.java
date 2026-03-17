package com.example.demo.Service;

import com.example.demo.Model.Curso;
import com.example.demo.Repository.CursoRepository;
import com.example.demo.Service.CursoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoServiceImp implements CursoService {

    private final CursoRepository repository;

    public CursoServiceImp(CursoRepository repository) {
        this.repository = repository;
    }

    @Override//GET
    public List<Curso> listar() {
        return repository.findAll();
        //SELECT * FROM curso;

    }

    @Override//POST
    public Curso guardar(Curso curso) {
        return repository.save(curso);
        //INSERT INTO curso (nombre)
        //VALUES ('Spring Boot');

    }

    @Override//PUT
    public Curso actualizar(Long id, Curso curso) {
        curso.setId(id);
        return repository.save(curso);
        //UPDATE curso
        //SET nombre = 'Java Spring Boot'
        //WHERE id = 1;
    }

    @Override//DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
        //DELETE FROM curso
        //WHERE id = 1;
    }
}