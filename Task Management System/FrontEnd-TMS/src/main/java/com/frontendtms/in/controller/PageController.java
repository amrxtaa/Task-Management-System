package com.frontendtms.in.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/home")
    public String homePage() {
        return "home"; // Renders home.html from templates folder
    }

    @GetMapping("/page2")
    public String page2() {
        return "page2"; // Renders page2.html from templates folder
    }
  
}
