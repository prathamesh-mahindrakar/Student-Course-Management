package com.studentmanagement.service;


import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;


import com.studentmanagement.dto.CourseDTO;
import com.studentmanagement.model.Courses;
import com.studentmanagement.repo.CourseRepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CourseServiceImpl implements CourseService{
	
	public static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);

	@Autowired
	private CourseRepo courseRepo;
	
	@Autowired
	private ModelMapper mapper;

	
	@Override
	public CourseDTO createCourse(CourseDTO courseDTO) {
		// TODO Auto-generated method stub
    	log.info("creating course with code: {}", courseDTO.getCourseCode());
		Courses courses =mapper.map(courseDTO, Courses.class);
	    courses.setActive(true);

		courseRepo.save(courses);
		return mapper.map(courses, CourseDTO.class);
	}


	@Override
	public boolean existsByCourseCode(String code) {
		// TODO Auto-generated method stub
    	log.info("checking if code exists: {}", code);
		return courseRepo.existsByCourseCodeIgnoreCase(code);
	}


	@Override
	public Page<CourseDTO> getCourses(int page, int size) {

	    log.info("list of course from: {}", page);

	    PageRequest pageRequest =
	            PageRequest.of(page, size, Sort.Direction.DESC, "id");

	    return courseRepo.findByActiveTrue(pageRequest)
	            .map(course -> mapper.map(course, CourseDTO.class));
	}


	@Override
	public CourseDTO getCourseById(Integer id) {
		// TODO Auto-generated method stub
		 Courses course = courseRepo.findById(id).orElseThrow(()-> new RuntimeException("No Course Found"));
		return mapper.map(course, CourseDTO.class);
	}


	@Override
	public CourseDTO updateCourse(Integer id, CourseDTO courseDTO) {
		// TODO Auto-generated method stub
		 Courses course = courseRepo.findById(id).orElseThrow(()-> new RuntimeException("No Course Found"));
		 
		 mapper.map(courseDTO, course);
		 
		 Courses updated = courseRepo.save(course);

		return mapper.map(updated, CourseDTO.class);
	}


	@Override
	public boolean existsByCourseCodeIgnoreCaseAndIdNot(String code, Integer id) {
		// TODO Auto-generated method stub
		
	    log.info("code from update page: {}, id: {}", code, id);
		
		return courseRepo.existsByCourseCodeIgnoreCaseAndIdNot(code, id);
	}


	@Override
	public List<CourseDTO> getAllCourses() {
		// TODO Auto-generated method stub
		return courseRepo.findByActiveTrue(Sort.by("courseName")).stream().map(course -> mapper.map(course, CourseDTO.class)).collect(Collectors.toList());
	}



}

