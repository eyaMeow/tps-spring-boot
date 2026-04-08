package com.example.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class GreetingController {

    // Using the Model parameter
    @GetMapping("/greeting")
    public String greeting(Model model) {
        model.addAttribute("message", "Hello, World!");
        return "greeting";
    }

    // Using ModelAndView
    @GetMapping("/greetingMV")
    public ModelAndView greetingMV() {
        ModelAndView mav = new ModelAndView("greeting");
        mav.addObject("message", "Hello, World (ModelAndView)!");
        return mav;
    }
}
