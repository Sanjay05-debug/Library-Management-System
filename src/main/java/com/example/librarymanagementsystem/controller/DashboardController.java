
package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.entity.BookIssue;
import com.example.librarymanagementsystem.repository.BookRepository;
import com.example.librarymanagementsystem.repository.MemberRepository;
import com.example.librarymanagementsystem.service.BookIssueService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Controller
public class DashboardController {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookIssueService bookIssueService;

    public DashboardController(BookRepository bookRepository,
                               MemberRepository memberRepository,
                               BookIssueService bookIssueService) {

        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.bookIssueService = bookIssueService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        List<BookIssue> issues = bookIssueService.getAllIssues();

        long totalBooks = bookRepository.count();
        long totalMembers = memberRepository.count();

        long issuedBooks = issues.stream()
                .filter(issue -> !issue.isReturned())
                .count();

        long overdueBooks = issues.stream()
                .filter(issue -> !issue.isReturned())
                .filter(issue -> issue.getDueDate() != null)
                .filter(issue -> issue.getDueDate().isBefore(LocalDate.now()))
                .count();

        List<BookIssue> recentActivities = issues.stream()
                .sorted(Comparator.comparing(BookIssue::getId).reversed())
                .limit(5)
                .toList();

        // Calculate Statistics Percentages

        long totalActivities = totalBooks + totalMembers + issuedBooks;

        int booksPercentage = totalActivities == 0 ? 0 :
                (int) (totalBooks * 100 / totalActivities);

        int membersPercentage = totalActivities == 0 ? 0 :
                (int) (totalMembers * 100 / totalActivities);

        int issuedPercentage = totalActivities == 0 ? 0 :
                (int) (issuedBooks * 100 / totalActivities);

        // Send Values to Dashboard

        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("totalMembers", totalMembers);
        model.addAttribute("issuedBooks", issuedBooks);
        model.addAttribute("overdueBooks", overdueBooks);
        model.addAttribute("recentActivities", recentActivities);

        model.addAttribute("booksPercentage", booksPercentage);
        model.addAttribute("membersPercentage", membersPercentage);
        model.addAttribute("issuedPercentage", issuedPercentage);

        return "dashboard";
    }
}
