package com.studentmanagement.repo;

import java.util.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentmanagement.model.Courses;



@Repository
public interface CourseRepo extends JpaRepository<Courses, Integer>{
	
	boolean existsByCourseCodeIgnoreCase(String code);
	
	boolean existsByCourseCodeIgnoreCaseAndIdNot(String code, Integer id);
	
	Page<Courses> findByActiveTrue(Pageable pageable);
	
	List<Courses> findByActiveTrue(Sort sort);
	
	
}
