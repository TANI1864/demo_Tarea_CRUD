package com.example.demo.Service;

import com.example.demo.Model.Categoria;
import com.example.demo.Repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImp implements CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaServiceImp(CategoriaRepository repository) {
        this.repository = repository;
    }

    @Override//GET
    public List<Categoria> listar() {
        return repository.findAll();
        //SELECT * FROM categoria;
    }

    @Override//POST
    public Categoria guardar(Categoria categoria) {
        return repository.save(categoria);
        //INSERT INTO categoria (nombre)
        //VALUES ('Programacion');
    }

    @Override//PUT
    public Categoria actualizar(Long id, Categoria categoria) {
        categoria.setId(id);
        return repository.save(categoria);
        //UPDATE categoria
        //SET nombre = 'Bases de Datos'
        //WHERE id = 1;
    }

    @Override//DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
        //DELETE FROM categoria
        //WHERE id = 1;
    }
}