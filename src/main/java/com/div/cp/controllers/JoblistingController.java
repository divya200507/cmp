package com.div.cp.controllers;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class JoblistingController {

    String url = "jdbc:mysql://localhost:3306/campus";
    String dbUsername = "root";
    String dbPassword = "root";

    @GetMapping("/jobs")
    public String showJobs(Model model) {

        List<String> jobs = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    url, dbUsername, dbPassword);

            String sql = "SELECT job_title FROM jobs";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                jobs.add(rs.getString("job_title"));
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        model.addAttribute("jobs", jobs);

        return "joblisting";
    }
}