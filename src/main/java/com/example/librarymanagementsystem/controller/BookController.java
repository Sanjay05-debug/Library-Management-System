
package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.entity.Book;
import com.example.librarymanagementsystem.service.BookService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Display all books
    @GetMapping("/books")
    public String booksPage(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("book", new Book());
        return "books";
    }

    // Add new book
    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book) {
        bookService.addBook(book);
        return "redirect:/books";
    }

    // Delete book
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }


    // Edit Book Page
    @GetMapping("/books/edit/{id}")
    public String editBookPage(@PathVariable Long id, Model model) {

        Book book = bookService.getBookById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        model.addAttribute("book", book);

        return "edit-book";
    }

    // Update Book
    @PostMapping("/books/update/{id}")
    public String updateBook(
            @PathVariable Long id,
            @ModelAttribute Book book) {

        bookService.updateBook(id, book);

        return "redirect:/books";
    }

}
