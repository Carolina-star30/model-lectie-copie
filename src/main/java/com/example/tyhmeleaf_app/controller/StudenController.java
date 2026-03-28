package com.example.tyhmeleaf_app.controller;

import com.example.tyhmeleaf_app.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class StudenController {

    @GetMapping("/showStudentForm")
    public String showForm(Model theModel) {

        //create a new student object
        Student theStudent = new Student();

        //add st object to the model
        theModel.addAttribute("student", theStudent);

        return "student-form";
    }

    @PostMapping("/processStudentForm")
    public String processForm(@ModelAttribute("student") Student theStudent) {

        System.out.println("theStudent: " + theStudent.getLastName() + " " + theStudent.getFirstName());

        return "student-confirmation";
    }
}
