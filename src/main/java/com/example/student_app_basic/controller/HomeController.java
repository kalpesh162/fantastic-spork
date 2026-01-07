package com.example.student_app_basic.controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/")
	public String home(Model model) {

		String message = "Welcome to Thymeleaf Dynamic Page";

		model.addAttribute("msg", message);
		model.addAttribute("name", "Ghanshyam Chopade");
		model.addAttribute("course", "Spring Boot + Thymeleaf Basics");

		return "home";
	}
}
