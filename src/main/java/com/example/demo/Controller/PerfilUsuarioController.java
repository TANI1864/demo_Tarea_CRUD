package com.example.demo.Controller;

import com.example.demo.Model.PerfilUsuario;
import com.example.demo.Service.PerfilUsuarioServiceImp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perfiles")
public class PerfilUsuarioController {

    private final PerfilUsuarioServiceImp perfilService;

    public PerfilUsuarioController(PerfilUsuarioServiceImp perfilService) {
        this.perfilService = perfilService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<PerfilUsuario>> listar(){
        return ResponseEntity.ok(perfilService.listar());
    }

    @PostMapping("/guardar")
    public ResponseEntity<PerfilUsuario> guardar(@RequestBody PerfilUsuario perfil){
        return ResponseEntity.status(201).body(perfilService.guardar(perfil));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        perfilService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<PerfilUsuario> actualizar(@PathVariable Long id,
                                                    @RequestBody PerfilUsuario perfil){
        return ResponseEntity.ok(perfilService.actualizar(id, perfil));
    }
}