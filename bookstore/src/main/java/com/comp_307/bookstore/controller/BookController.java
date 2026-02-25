package com.comp_307.bookstore.controller;

import com.comp_307.bookstore.model.Book;
import com.comp_307.bookstore.repository.BookRepository;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // ===============================
    // LIST ALL BOOKS
    // ===============================
    @GetMapping
    public String listBooks(Model model) {

        List<Book> books = bookRepository.findAll();

        model.addAttribute("books", books);
        model.addAttribute("totalBooks", books.size());

        return "list";
    }

    // ===============================
    // SHOW ADD FORM
    // ===============================
    @GetMapping("/new")
    public String showAddForm(Model model) {

        model.addAttribute("book", new Book());
        model.addAttribute("categories", getCategories());

        return "add";
    }

    // ===============================
    // SAVE BOOK
    // ===============================
    @PostMapping("/save")
    public String saveBook(@Valid @ModelAttribute("book") Book book,
                           BindingResult result,
                           Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categories", getCategories());
            return "add";
        }

        bookRepository.save(book);

        return "redirect:/books";
    }

    // ===============================
    // EDIT FORM
    // ===============================
    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book ID"));

        model.addAttribute("book", book);
        model.addAttribute("categories", getCategories());

        return "edit";
    }

    // ===============================
    // UPDATE
    // ===============================
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categories", getCategories());
            return "edit";
        }

        book.setId(id);
        bookRepository.save(book);

        return "redirect:/books";
    }

    // ===============================
    // DELETE
    // ===============================
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {

        bookRepository.deleteById(id);

        return "redirect:/books";
    }

    // ===============================
    // SEARCH
    // ===============================
    @GetMapping("/search")
    public String searchBooks(@RequestParam String keyword, Model model) {

        List<Book> books =
                bookRepository.findByTitleContainingIgnoreCase(keyword);

        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);
        model.addAttribute("totalBooks", books.size());

        return "list";
    }

    // ===============================
    // CATEGORY LIST
    // ===============================
    private List<String> getCategories() {
        return List.of(
                "Programming",
                "Science",
                "Fiction",
                "Business",
                "Education"
        );
    }
}