package com.tp3.tp3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalTime;

@Controller
public class HelloController {

    @GetMapping("/")
    public String index(Model model) {
        // Data from Tuto 1
        model.addAttribute("heure", LocalTime.now().toString());
        model.addAttribute("clef", "Hello from A2");

        return "index"; // Returns index.jsp
    }
}