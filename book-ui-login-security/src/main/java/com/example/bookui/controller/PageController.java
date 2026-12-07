package com.example.bookui.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class PageController {
  @GetMapping("/") public String home() { return "redirect:/books"; }
  @GetMapping("/login") public String login() { return "login"; }
}
