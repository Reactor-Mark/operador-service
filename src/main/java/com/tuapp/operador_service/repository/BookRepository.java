package com.tuapp.operador_service.repository;

// Update the import path to match your project's structure
import com.tuapp.operador_service.entity.OperadorBook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<OperadorBook, Integer> {
}
