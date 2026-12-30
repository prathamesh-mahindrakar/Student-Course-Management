package com.studentmanagement.controller;

import org.slf4j.Logger;
import org.springframework.web.bind.annotation.PathVariable;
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
import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.model.Students;
import com.studentmanagement.service.StudentService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/students")
public class StudentController {

    public static final Logger log =
            LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    // Show Add Student Page
    @GetMapping("/new")
    public String showCreateStudent(Model model) {

        log.info("Get /new - showing create student page");

        model.addAttribute("studentDto", new StudentDTO());

        return "add-student";
    }

    // Save Student
    @PostMapping("/save")
    public String createStudent(
            @Valid @ModelAttribute("studentDto") StudentDTO studentDTO,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        log.info("Post /save - create student request received.");

        if (bindingResult.hasErrors()) {

            log.error("Post /save - validation error.");

            return "add-student";
        }

        if (studentService.existsByEmailIgnoreCase(studentDTO.getEmail())) {

            log.error("Post /save - email already exists.");

            bindingResult.rejectValue(
                    "email",
                    "error.email",
                    "Email already exists"
            );

            return "add-student";
        }

        studentService.createStudent(studentDTO);

        redirectAttributes.addFlashAttribute(
                "message",
                "Student created successfully"
        );

        log.info("Post /students/save - Student created successfully.");

        return "redirect:/students/list";
    }

    // Student List With Pagination
    @GetMapping("/list")
    public String listStudent(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            Model model) {

        log.info("Get /list - showing student list page.");

        Page<StudentDTO> students =
                studentService.getStudents(page, size);

        model.addAttribute("students", students);

        return "students";
    }
    
    @GetMapping("/{id}")
	public String getStudentById(@PathVariable Integer id, Model model) {
		StudentDTO studentDTO = studentService.getStudentById(id);
		model.addAttribute("student",studentDTO);
		return "view-student";
	}
    
    @GetMapping("/view/{id}")
    public String viewStudent(@PathVariable Integer id, Model model) {
        StudentDTO student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        return "view-student";
    }
    
    @GetMapping("/edit/{id}")
	public String editStudent(@PathVariable Integer id, Model model) {

		StudentDTO studentDTO = studentService.getStudentById(id);

		model.addAttribute("studentDto", studentDTO);

		return "edit-student";
	}
    
    @PostMapping("/{id}/update")
    public String updateStudent(
            @PathVariable Integer id,
            @Valid @ModelAttribute("studentDto") StudentDTO studentDTO,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        log.info("Post /{id}/update - update student request received. {}", id);

        if (bindingResult.hasErrors()) {

            log.error("Post /{id}/update - page return due to validation error.");

            return "edit-student";
        }
        
        if (studentService.existsByEmailIgnoreCaseAndIdNot(
                studentDTO.getEmail(), id)) {

            bindingResult.rejectValue(
                "email",
                "error.email",
                "Email already exists"
            );

            return "edit-student";
        }

        studentService.updateStudent(id, studentDTO);

        redirectAttributes.addFlashAttribute(
                "message", "Student updated successfully");

        log.info("Post /{id}/update - Student updated successfully.");

        return "redirect:/students/list";
    }
    

    
}