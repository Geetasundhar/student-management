package com.demo.student_management.controller;



import com.demo.student_management.entity.Student;
import com.demo.student_management.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    StudentRepository repo;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("students", repo.findAll());

        return "index";
    }

    @GetMapping("/add")
    public String addStudentForm(Model model) {

        model.addAttribute("student", new Student());

        return "add-student";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {

        repo.save(student);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {

        repo.deleteById(id);

        return "redirect:/";
    }
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Controller working";
    }
}