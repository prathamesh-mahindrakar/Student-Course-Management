package com.studentmanagement.service;

import org.springframework.data.domain.Page;

import java.util.List;

import com.studentmanagement.dto.CourseDTO;import com.studentmanagement.model.Courses;


public interface CourseService {
	
	CourseDTO createCourse(CourseDTO courseDTO);
	
	boolean existsByCourseCode(String code);
	
	boolean existsByCourseCodeIgnoreCaseAndIdNot(String code, Integer id);

	
	Page<CourseDTO> getCourses(int page, int size);
	
	CourseDTO getCourseById(Integer id);
	
	CourseDTO updateCourse(Integer id,CourseDTO courseDTO);
	
	List<CourseDTO> getAllCourses();
	

	

}
