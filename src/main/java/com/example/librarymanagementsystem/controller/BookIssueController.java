
package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.repository.BookRepository;
import com.example.librarymanagementsystem.service.BookIssueService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class BookIssueController {

    private final BookIssueService bookIssueService;
    private final BookRepository bookRepository;

    public BookIssueController(BookIssueService bookIssueService,
                               BookRepository bookRepository) {
        this.bookIssueService = bookIssueService;
        this.bookRepository = bookRepository;
    }

    @GetMapping("/issues")
    public String showIssues(Model model) {
        model.addAttribute("issues", bookIssueService.getAllIssues());
        model.addAttribute("books", bookRepository.findAll());
        return "issues";
    }

    @PostMapping("/issues/issue")
    public String issueBook(
            @RequestParam Long bookId,
            @RequestParam String studentName,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dueDate) {

        bookIssueService.issueBook(bookId, studentName, dueDate);
        return "redirect:/issues";
    }

    @GetMapping("/issues/return/{id}")
    public String returnBook(@PathVariable Long id) {
        bookIssueService.returnBook(id);
        return "redirect:/issues";
    }
}
