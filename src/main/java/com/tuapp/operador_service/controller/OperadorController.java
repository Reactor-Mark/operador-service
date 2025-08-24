package com.tuapp.operador_service.controller;

import com.tuapp.operador_service.entity.Operador;
import com.tuapp.operador_service.service.OperadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operadores")
public class OperadorController {
    private final OperadorService service;

    public OperadorController(OperadorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Operador> listar() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Operador obtenerPorId(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Operador crear(@RequestBody Operador operador) {
        return service.save(operador);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.delete(id);
    }
}
