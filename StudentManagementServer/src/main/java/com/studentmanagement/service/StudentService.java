package com.studentmanagement.service;

import org.springframework.data.domain.Page;
import java.util.*;

import com.studentmanagement.dto.EnrollmentSummaryDTO;
import com.studentmanagement.dto.StudentDTO;

public interface StudentService {
	
	boolean existsByEmailIgnoreCase(String email);
	
	boolean existsByEmailIgnoreCaseAndIdNot(String email, Integer id);

	
	StudentDTO createStudent(StudentDTO studentDTO);
	
	Page<StudentDTO> getStudents(int page,int size);
	
	public StudentDTO getStudentById(Integer id);
	
	StudentDTO updateStudent(Integer id,StudentDTO studentDTO);
	
	public List<StudentDTO> getAllStudents();
	


}
