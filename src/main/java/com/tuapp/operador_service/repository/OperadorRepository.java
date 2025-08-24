package com.tuapp.operador_service.repository;

import com.tuapp.operador_service.entity.Operador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperadorRepository extends JpaRepository<Operador, Long> {
}
