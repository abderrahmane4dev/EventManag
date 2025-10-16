package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "redirect:/todos";
    } 
    @GetMapping("/test")
    public String test() {
        return "test"; // ça renvoie à une vue test.html dans templates, ou juste un texte si tu utilises @ResponseBody
    }

}