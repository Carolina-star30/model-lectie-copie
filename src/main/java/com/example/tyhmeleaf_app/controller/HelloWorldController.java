package com.example.tyhmeleaf_app.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {

    //metoda pentru a afisa formularul HTML initial

    @RequestMapping("/showForm")
    public String showForm() {
        return "helloworld-form";
    }

    //metoda se ocupa de procesarea datelor din formularul html
    @GetMapping("/processForm")
    public String processForm() {
        return "helloworld";
    }

    @RequestMapping("/greetingNewForm")
    public String generateGreeting(@RequestParam("studentName") String theName, Model model) {

        //retrieve the request param from the HTML
        //String theName = request.getParameter("studentName");

        // transform the input to uppercase
        theName = theName.toUpperCase();

        // build the response message
        //String result = "Welcome, " + theName;
        String result = "Submission successful. User: " + theName;

        //add the message to the model
        model.addAttribute("message", result);
        return "helloworld";
    }

}
