package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAll() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable int id) {
        return bookService.getBookById(id).orElse(null);
    }

    @PostMapping
    public String add(@RequestBody Book book) {
        bookService.addBook(book);
        return "Book added successfully!";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable int id, @RequestBody Book book) {
        return bookService.updateBook(id, book) ? "Updated!" : "Not Found!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return bookService.deleteBook(id) ? "Deleted!" : "Not Found!";
    }
}