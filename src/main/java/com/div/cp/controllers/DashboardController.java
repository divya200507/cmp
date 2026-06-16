package com.div.cp.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class DashboardController {
		    @GetMapping("/student-dashbord")
	    public String showDashboard() {
	        return "student-dashbord";
	    }
	

}
