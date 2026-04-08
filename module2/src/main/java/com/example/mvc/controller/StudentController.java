package com.example.mvc.controller;

import com.example.mvc.model.Student;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {

    @GetMapping("/studentForm")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "studentForm";
    }

    @PostMapping("/students")
    public String registerStudent(@Valid @ModelAttribute Student student,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "studentForm";
        }

        // studentService.save(student); // Service implied by lecture
        return "redirect:/students";
    }
}
