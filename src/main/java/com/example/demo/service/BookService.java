package com.example.demo.service;

import com.example.demo.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();

    public BookService() {
        books.add(new Book(1, "Java Programming", "Author A"));
        books.add(new Book(2, "Spring Boot Basics", "Author B"));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst();
    }

    public void addBook(Book book) {
        // Tìm ID lớn nhất hiện có, nếu danh sách trống thì bắt đầu từ 1
        int maxId = books.stream()
                .mapToInt(Book::getId)
                .max()
                .orElse(0);
        book.setId(maxId + 1);
        books.add(book);
    }


    public boolean updateBook(int id, Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.set(i, updatedBook);
                return true;
            }
        }
        return false;
    }

    public boolean deleteBook(int id) {
        return books.removeIf(b -> b.getId() == id);
    }
}