package com.tuapp.operador_service.controller;

import com.tuapp.operador_service.entity.OperadorBook;
import com.tuapp.operador_service.repository.BookRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    // Inyección por constructor
    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // GET /books -> devuelve todos los libros
    @GetMapping
    public List<OperadorBook> getAllBooks() {
        return bookRepository.findAll();
    }
}
