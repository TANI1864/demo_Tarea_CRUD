package com.example.demo.Controller;

import com.example.demo.Model.Libro;
import com.example.demo.Service.LibroServiceImp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroServiceImp libroService;

    public LibroController(LibroServiceImp libroService) {
        this.libroService = libroService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Libro>> listar(){
        return ResponseEntity.ok(libroService.listar());
    }

    @PostMapping("/guardar")
    public ResponseEntity<Libro> guardar(@RequestBody Libro libro){
        return ResponseEntity.status(201).body(libroService.guardar(libro));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id,
                                            @RequestBody Libro libro){
        return ResponseEntity.ok(libroService.actualizar(id, libro));
    }
}