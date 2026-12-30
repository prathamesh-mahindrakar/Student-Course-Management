package com.studentmanagement.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.studentmanagement.dto.CourseDTO;
import com.studentmanagement.dto.EnrollmentSummaryDTO;
import com.studentmanagement.dto.EntrollmentDTO;
import com.studentmanagement.service.CourseService;
import com.studentmanagement.service.EntrollmentService;
import com.studentmanagement.service.StudentService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("entrollments")
public class EntrollmentController {
	
	@Autowired
	private CourseService courseService;
	
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private EntrollmentService entrollmentService;
	
	public static final Logger log = LoggerFactory.getLogger(EntrollmentController.class);
	
	@GetMapping("/showEnroll")
	public String showEntrollment(Model model) {
		log.info("Get /entrollments/showEntroll - showing entrollment page.");
		
		model.addAttribute("entrollmentDto", new EntrollmentDTO());
		model.addAttribute("courseList",courseService.getAllCourses());
		model.addAttribute("studentList",studentService.getAllStudents());

		return "enroll-course";
	}
	
	@GetMapping("/enrollmentList")
	public String showEnroll(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            Model model, @RequestParam(value = "message", required = false) String message) {
		
		log.info("Get /enrollmentList - showing enrollment list page");
		
		Page<EnrollmentSummaryDTO> ePage = entrollmentService.getEnrolledStudents(page, size);
		
		model.addAttribute("students", ePage);
		model.addAttribute("message",message);
		
		return "enrolled-students";
	}
	
	@PostMapping("/enrollCourse")
	public String enrollCourse(@Valid @ModelAttribute("entrollmentDto") EntrollmentDTO entrollmentDTO, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
		log.info("Post /enrollCourse - entrollment request received.");
		
		if(bindingResult.hasErrors()) {
			model.addAttribute("courseList",courseService.getAllCourses());
			model.addAttribute("studentList",studentService.getAllStudents());
			return "enroll-course";
		}
		
		entrollmentService.enrollStudentToCourses(entrollmentDTO);
		redirectAttributes.addAttribute("message","Enrollment Successfully");
		
		log.info("Post /entrollments/entrollCourse -  entrollment Successfully.");

		
		return "redirect:/entrollments/enrollmentList";
	}
	
	@GetMapping("/getStudentEntrollmentDetails/{id}")
	public String getStudentEntrollmentDetails(@PathVariable Integer id, Model model, @RequestParam(defaultValue = "enrollments") String source) {
		
		EnrollmentSummaryDTO enrollmentSummaryDTO = entrollmentService.findEnrolledStudentCourseDetails(id);
		
		model.addAttribute("enrollmentSummaryDTO",enrollmentSummaryDTO);
		model.addAttribute("source", source);
		return "enrollment-details";
		
	}
	
	
	

}
