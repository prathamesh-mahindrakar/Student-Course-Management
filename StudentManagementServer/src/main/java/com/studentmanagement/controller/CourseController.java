package com.studentmanagement.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.studentmanagement.dto.CourseDTO;
import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.expection.GlobalExceptionHandler;
import com.studentmanagement.service.CourseService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/course")
public class CourseController {

	public static final Logger log = LoggerFactory.getLogger(CourseController.class);

	@Autowired
	private CourseService courseService;

	@GetMapping("/new")
	public String showCreateCourse(Model model) {
		log.info("Get /course/new - showing create course page.");
		model.addAttribute("courseDto", new CourseDTO());

		return "add-course";
	}

	@GetMapping("/list")
	public String listCourses(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size,
			Model model, @RequestParam(value = "messsage",required = false) String message) {
		log.info("Get /course/list - showing course list page.");

		Page<CourseDTO> courses = courseService.getCourses(page, size);
		model.addAttribute("courses", courses);
		model.addAttribute("message", message);
		return "courses";
	}

	@PostMapping("/save")
	public String createCourse(@Valid @ModelAttribute("courseDto") CourseDTO courseDTO, BindingResult bindingResult,
			RedirectAttributes redirectAttributes) {

		log.info("Post /course/save - create course request received.");

		if (bindingResult.hasErrors()) {
			log.error("Post /course/save - page return due to validation error.");
			return "add-course";
		}

		if (courseService.existsByCourseCode(courseDTO.getCourseCode())) {
			log.error("Post /course/save - Course Code already exists.");

			bindingResult.rejectValue("courseCode", "error.courseCode", "Course Code already exists");

			return "add-course";
		}

		courseService.createCourse(courseDTO);

		redirectAttributes.addFlashAttribute("message", "Course created successfully");

		log.info("Post /course/save - Course created successfully.");

		return "redirect:/course/list";
	}

	@GetMapping("/view/{id}")
	public String getCourseById(@PathVariable Integer id, Model model) {

		CourseDTO course = courseService.getCourseById(id);

		model.addAttribute("course", course);

		return "view-course";
	}

	@GetMapping("/edit/{id}")
	public String editCourse(@PathVariable Integer id, Model model) {

		CourseDTO course = courseService.getCourseById(id);

		model.addAttribute("courseDto", course);

		return "edit-course";
	}

	@PostMapping("/{id}/update")
	public String updateCourse(@PathVariable Integer id, @Valid @ModelAttribute("courseDto") CourseDTO courseDTO,
			BindingResult bindingResult, RedirectAttributes redirectAttributes) {

		log.info("Post /{id}/update - update course request received. {}", id);

		if (bindingResult.hasErrors()) {
			log.error("Post /{id}/update - page return due to validation error.");
			return "edit-course";
		}

		if (courseService.existsByCourseCodeIgnoreCaseAndIdNot(courseDTO.getCourseCode(),id)) {
			log.error("Post /{id}/update - Course Code already exists.");

			bindingResult.rejectValue("courseCode", "error.courseCode", "Course Code already exists");

			return "edit-course";

		}
		courseService.updateCourse(id, courseDTO);

		redirectAttributes.addFlashAttribute("message", "Course updated successfully");

		log.info("Post /{id}/update - Course updated successfully.");

		return "redirect:/course/list";
	}
	
	
}