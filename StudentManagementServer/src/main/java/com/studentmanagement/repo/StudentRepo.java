package com.studentmanagement.repo;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.studentmanagement.model.Students;

import java.time.LocalDateTime;
import java.util.*;



@Repository
public interface StudentRepo extends JpaRepository<Students, Integer>{
	
	boolean existsByEmailIgnoreCase(String email);
	
	boolean existsByEmailIgnoreCaseAndIdNot(String email, Integer id);
	
	List<Students> findByActiveTrue();
	
	Page<Students> findByActiveTrue(Pageable pageable);
	
	  @Query(
		        value = """
		            SELECT DISTINCT s
		            FROM Students s
		            JOIN s.entrollments e
		            """,
		        countQuery = """
		            SELECT COUNT(DISTINCT s)
		            FROM Students s
		            JOIN s.entrollments e
		            """
		    )
		    Page<Students> findEnrolledStudents(Pageable pageable);
	  
	  
	  @Query(""" 
	  		SELECT s
	  		FROM Students s
	  		JOIN fetch s.entrollments e
	  		JOIN fetch e.course c 
	  		WHERE s.id = :id

	  		""")	  
	  Optional<Students> findEnrolledStudentCourseDetails(@Param("id") Integer id);
	  
	  long countByCreatedAtGreaterThanEqualAndCreatedAtLessThan(
		        LocalDateTime startDate,
		        LocalDateTime endDate
		);
}
