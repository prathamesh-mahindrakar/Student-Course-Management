package com.studentmanagement.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.studentmanagement.service.DashboardService;
import com.studentmanagement.service.EntrollmentService;

@Controller
public class DashboardController {
	
	public static final Logger log = LoggerFactory.getLogger(DashboardController.class);

	@Autowired
	private DashboardService dashboardService;
	
	@Autowired
	private EntrollmentService entrollmentService;
	
	@GetMapping("/dashboard")
	public String dashboard(Model model) {
		
		model.addAttribute("dashboardStats",dashboardService.getDashboardStats());
		model.addAttribute("students", entrollmentService.getRecentlyEnrolledStudents());

		return "dashboard";
	}

}
