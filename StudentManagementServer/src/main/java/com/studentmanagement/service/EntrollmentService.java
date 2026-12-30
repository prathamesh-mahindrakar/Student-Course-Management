package com.studentmanagement.service;

import java.util.*;
import org.springframework.data.domain.Page;

import com.studentmanagement.dto.EnrollmentSummaryDTO;
import com.studentmanagement.dto.EntrollmentDTO;

public interface EntrollmentService {
	
	void enrollStudentToCourses(EntrollmentDTO entrollmentDTO);
	
	Page<EnrollmentSummaryDTO> getEnrolledStudents(int page,int size);
	
	EnrollmentSummaryDTO findEnrolledStudentCourseDetails(Integer studentId);

	List<EnrollmentSummaryDTO> getRecentlyEnrolledStudents();


}
