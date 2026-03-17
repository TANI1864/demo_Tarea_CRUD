package com.example.demo.Service;

import com.example.demo.Model.Libro;
import com.example.demo.Repository.LibroRepository;
import com.example.demo.Service.LibroService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImp implements LibroService {

    private final LibroRepository repository;

    public LibroServiceImp(LibroRepository repository) {
        this.repository = repository;
    }

    @Override//GET
    public List<Libro> listar() {
        return repository.findAll();
        //SELECT * FROM libro;
    }

    @Override//POST
    public Libro guardar(Libro libro) {
        return repository.save(libro);
        //INSERT INTO libro (titulo, autor)
        //VALUES ('Spring Boot', 'Rod Johnson');

    }

    @Override//PUT
    public Libro actualizar(Long id, Libro libro) {
        libro.setId(id);
        return repository.save(libro);
        //UPDATE libro
        //SET titulo = 'Spring Boot Avanzado',
        //    autor = 'Rod Johnson'
        //WHERE id = 1;
    }

    @Override//DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
    //DELETE FROM libro
    //WHERE id = 1;
}