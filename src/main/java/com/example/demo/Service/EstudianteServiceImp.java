package com.example.demo.Service;

import com.example.demo.Model.Estudiante;
import com.example.demo.Repository.EstudianteRepository;
import com.example.demo.Service.EstudianteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteServiceImp implements EstudianteService {

    private final EstudianteRepository repository;

    public EstudianteServiceImp(EstudianteRepository repository) {
        this.repository = repository;
    }

    @Override//GET
    public List<Estudiante> listar() {
        return repository.findAll();
        //SELECT * FROM estudiante;
    }

    @Override//POST
    public Estudiante guardar(Estudiante estudiante) {
        return repository.save(estudiante);
        //INSERT INTO estudiante (nombre, correo)
        //VALUES ('Juan Perez', 'juan@gmail.com');

    }

    @Override//PUT
    public Estudiante actualizar(Long id, Estudiante estudiante) {
        estudiante.setId(id);
        return repository.save(estudiante);
        //UPDATE estudiante
        //SET nombre = 'Juan Carlos Perez',
        //    correo = 'juanperez@gmail.com'
        //WHERE id = 1;
    }

    @Override//DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
        //DELETE FROM estudiante
        //WHERE id = 1;
    }
}