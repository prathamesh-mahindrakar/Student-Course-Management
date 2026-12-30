package com.studentmanagement.dto;

import java.math.BigDecimal;
import java.util.*;

public class EnrollmentSummaryDTO {
	
	private Integer studentId;
	
	private String studentName;
	
	private String email;
	
	private int courseCount;
	
	private BigDecimal totalFee;

	private List<CourseDTO> courseList = new ArrayList<>();

	public EnrollmentSummaryDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EnrollmentSummaryDTO(Integer studentId, String studentName, String email, int courseCount,
			BigDecimal totalFee, List<CourseDTO> courseList) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.email = email;
		this.courseCount = courseCount;
		this.totalFee = totalFee;
		this.courseList = courseList;
	}

	public Integer getStudentId() {
		return studentId;
	}

	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getCourseCount() {
		return courseCount;
	}

	public void setCourseCount(int courseCount) {
		this.courseCount = courseCount;
	}

	public BigDecimal getTotalFee() {
		return totalFee;
	}

	public void setTotalFee(BigDecimal totalFee) {
		this.totalFee = totalFee;
	}

	public List<CourseDTO> getCourseList() {
		return courseList;
	}

	public void setCourseList(List<CourseDTO> courseList) {
		this.courseList = courseList;
	}

	@Override
	public String toString() {
		return "EnrollmentSummaryDTO [studentId=" + studentId + ", studentName=" + studentName + ", email=" + email
				+ ", courseCount=" + courseCount + ", totalFee=" + totalFee + ", courseList=" + courseList + "]";
	}
	
	
	

}
