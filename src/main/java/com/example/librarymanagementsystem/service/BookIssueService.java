package com.example.librarymanagementsystem.service;

import com.example.librarymanagementsystem.entity.Book;
import com.example.librarymanagementsystem.entity.BookIssue;
import com.example.librarymanagementsystem.repository.BookIssueRepository;
import com.example.librarymanagementsystem.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookIssueService {

    private final BookIssueRepository bookIssueRepository;
    private final BookRepository bookRepository;

    public BookIssueService(BookIssueRepository bookIssueRepository,
                            BookRepository bookRepository) {
        this.bookIssueRepository = bookIssueRepository;
        this.bookRepository = bookRepository;
    }

    public List<BookIssue> getAllIssues() {
        return bookIssueRepository.findAll();
    }

    public void issueBook(Long bookId, String studentName, LocalDate dueDate) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (!book.isAvailable()) {
            throw new RuntimeException("Book is not available");
        }

        BookIssue issue = new BookIssue();
        issue.setBook(book);
        issue.setStudentName(studentName);
        issue.setIssueDate(LocalDate.now());
        issue.setDueDate(dueDate);
        issue.setReturned(false);

        book.setAvailable(false);

        bookRepository.save(book);
        bookIssueRepository.save(issue);
    }

    public void returnBook(Long issueId) {

        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        if (!issue.isReturned()) {
            issue.setReturned(true);
            issue.getBook().setAvailable(true);

            bookRepository.save(issue.getBook());
            bookIssueRepository.save(issue);
        }
    }
}