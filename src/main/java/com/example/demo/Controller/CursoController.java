package com.example.demo.Controller;

import com.example.demo.Model.Curso;
import com.example.demo.Service.CursoServiceImp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoServiceImp cursoService;

    public CursoController(CursoServiceImp cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Curso>> listar(){
        return ResponseEntity.ok(cursoService.listar());
    }

    @PostMapping("/guardar")
    public ResponseEntity<Curso> guardar(@RequestBody Curso curso){
        return ResponseEntity.status(201).body(cursoService.guardar(curso));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        cursoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id,
                                            @RequestBody Curso curso){
        return ResponseEntity.ok(cursoService.actualizar(id, curso));
    }
}