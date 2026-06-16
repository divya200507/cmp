package com.div.cp.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterController {

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register"; // register.jsp
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("phone") String phone,
            @RequestParam("gender") String gender,
            @RequestParam("dob") String dob,
            @RequestParam("college") String college,
            @RequestParam("department") String department,
            @RequestParam("graduationyear") String graduationYear,
            @RequestParam("cgpa") String cgpa,
            @RequestParam("tenth") String tenth,
            @RequestParam("intermediate") String intermediate) {

        String fullname = firstname + " " + lastname;

        try {
            // Call Service/DAO here
            System.out.println("Name: " + fullname);
            System.out.println("Email: " + email);

            // Save data into database

        } catch (Exception e) {
            e.printStackTrace();
            return "register";
        }

        return "redirect:/login";
    }
}