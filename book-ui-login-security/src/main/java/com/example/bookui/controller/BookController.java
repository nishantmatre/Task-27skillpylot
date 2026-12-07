package com.example.bookui.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
@Controller
public class BookController {
  record Book(String title, String author, String category) {}
  @GetMapping("/books")
  public String books(Model model) {
    model.addAttribute("books", List.of(
      new Book("Clean Code", "Robert C. Martin", "Software"),
      new Book("The Java Programming Language", "James Gosling et al.", "Programming"),
      new Book("Spring in Action", "Craig Walls", "Frameworks")));
    return "books";
  }
}
