package org.example.thuchanh_session06.controller;

import org.example.thuchanh_session06.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.*;
@Controller
@RequestMapping("/books")
public class BookController {
    private List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(1, "Harry Potter", "JK Rowling", 2500000));
        books.add(new Book(2, "Doraemon", "Fujiko F Fujio",20000));
        books.add(new Book(3, "Dế mèn phiêu lưu kí", "Tô Hoài",25000));
        books.add(new Book(2, "Conan", "Gosho Aoyama",30000));
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        return "book-list";
    }

    @GetMapping("/{id}")
    public String viewBook(@PathVariable("id") int id, Model model) {
        Book book = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("book", book);
        return "book-detail";
    }
}


