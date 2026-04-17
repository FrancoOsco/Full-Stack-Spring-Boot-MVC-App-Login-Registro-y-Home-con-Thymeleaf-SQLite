package com.curso.marcos_de_desarroll_web.springboot.web.springboot_web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping({"/", "/about", "/service", "/product", "/price", "/team", 
                 "/testimonial", "/blog", "/detail", "/contact", "/perfil", "/mi-cuenta"})
    public String showPage() {
        return "redirect:/home";
    }
}
