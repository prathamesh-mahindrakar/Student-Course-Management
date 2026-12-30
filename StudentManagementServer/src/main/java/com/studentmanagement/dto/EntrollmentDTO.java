package com.studentmanagement.dto;

import java.util.*;

import jakarta.validation.constraints.NotNull;

public class EntrollmentDTO {

	@NotNull(message = "Student is required")
	private Integer studentId;
	
	private List<Integer> courseIds = new ArrayList<>();

	public EntrollmentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EntrollmentDTO(Integer studentId, List<Integer> courseIds) {
		super();
		this.studentId = studentId;
		this.courseIds = courseIds;
	}

	public Integer getStudentId() {
		return studentId;
	}

	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}

	public List<Integer> getCourseIds() {
		return courseIds;
	}

	public void setCourseIds(List<Integer> courseIds) {
		this.courseIds = courseIds;
	}

	@Override
	public String toString() {
		return "EntrollmentDTO [studentId=" + studentId + ", courseIds=" + courseIds + "]";
	}
	
	
 

}
