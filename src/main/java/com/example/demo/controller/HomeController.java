package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;

    @GetMapping("/home")
    public String index() {
        return "index";
    }

    // Hiển thị danh sách
    @GetMapping("/books-ui")
    public String showBooks(Model model) {
        model.addAttribute("listBooks", bookService.getAllBooks());
        return "book-list";
    }

    // --- CHỨC NĂNG THÊM ---
    @GetMapping("/add-book")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book()); // Tạo đối tượng trống cho form
        return "add-book";
    }

    @PostMapping("/save-book")
    public String saveBook(@ModelAttribute("book") Book book) {
        bookService.addBook(book);
        return "redirect:/books-ui"; // Lưu xong quay về danh sách
    }

    // --- CHỨC NĂNG SỬA ---
    @GetMapping("/edit-book/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Book book = bookService.getBookById(id).orElse(null);
        model.addAttribute("book", book);
        return "edit-book";
    }

    @PostMapping("/update-book")
    public String updateBook(@ModelAttribute("book") Book book) {
        bookService.updateBook(book.getId(), book);
        return "redirect:/books-ui";
    }

    // --- CHỨC NĂNG XÓA ---
    @GetMapping("/delete-book/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books-ui";
    }
}