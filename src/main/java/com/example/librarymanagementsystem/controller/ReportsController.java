
package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.entity.BookIssue;
import com.example.librarymanagementsystem.repository.BookRepository;
import com.example.librarymanagementsystem.repository.MemberRepository;
import com.example.librarymanagementsystem.service.BookIssueService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ReportsController {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookIssueService bookIssueService;

    public ReportsController(BookRepository bookRepository,
                             MemberRepository memberRepository,
                             BookIssueService bookIssueService) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.bookIssueService = bookIssueService;
    }

    @GetMapping("/reports")
    public String showReports(Model model) {

        List<BookIssue> issues = bookIssueService.getAllIssues();

        model.addAttribute("allIssues", issues);

        long totalBooks = bookRepository.count();
        long totalMembers = memberRepository.count();

        long issuedBooks = issues.stream()
                .filter(issue -> !issue.isReturned())
                .count();

        long returnedBooks = issues.stream()
                .filter(BookIssue::isReturned)
                .count();

        long overdueBooks = issues.stream()
                .filter(issue -> !issue.isReturned())
                .filter(issue -> issue.getDueDate() != null)
                .filter(issue -> issue.getDueDate().isBefore(LocalDate.now()))
                .count();

        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("totalMembers", totalMembers);
        model.addAttribute("issuedBooks", issuedBooks);
        model.addAttribute("returnedBooks", returnedBooks);
        model.addAttribute("overdueBooks", overdueBooks);

        return "reports";
    }
}
