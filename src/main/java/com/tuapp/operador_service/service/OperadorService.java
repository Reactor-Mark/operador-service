package com.tuapp.operador_service.service;

import org.springframework.stereotype.Service;
import com.tuapp.operador_service.entity.Operador;
import com.tuapp.operador_service.repository.OperadorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class OperadorService {
    private final OperadorRepository repository;

    public OperadorService(OperadorRepository repository) {
        this.repository = repository;
    }

    public List<Operador> findAll() {
        return repository.findAll();
    }

    public Optional<Operador> findById(Long id) {
        return repository.findById(id);
    }

    public Operador save(Operador operador) {
        return repository.save(operador);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
