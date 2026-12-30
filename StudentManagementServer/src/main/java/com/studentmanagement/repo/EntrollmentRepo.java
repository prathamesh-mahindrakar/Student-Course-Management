package com.studentmanagement.repo;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.studentmanagement.model.Entrollment;

@Repository
public interface EntrollmentRepo extends JpaRepository<Entrollment, Integer>{

	boolean existsByStudentIdAndCourseId(Integer studentId, Integer courseId);
	
	
	@Query("""
		    SELECT COUNT(DISTINCT e.student.id)
		    FROM Entrollment e
		    WHERE e.enrolledDate >= :startDate
		    AND e.enrolledDate < :endDate
		""")
		long countDistinctStudentByEnrolledDateBetween(
		        @Param("startDate") LocalDateTime startDate,
		        @Param("endDate") LocalDateTime endDate
		);}
