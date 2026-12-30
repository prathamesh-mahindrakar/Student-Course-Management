package com.studentmanagement.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CourseDTO {

    private Integer id;

    @NotBlank(message = "Course Name is required")
    @Size(max = 150, message = "Max of 150 characters allowed")
    private String courseName;

    @NotBlank(message = "Course code is required")
    private String courseCode;

    @NotBlank(message = "Course Duration is required")
    private String duration;

    @NotNull(message = "Course fee is required")
    private BigDecimal fees;

    @Size(max = 500, message = "Max of 500 characters allowed")
    private String description;
    
    private boolean active;

	public CourseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CourseDTO(Integer id,
			@NotBlank(message = "Course Name is required") @Size(max = 150, message = "Max of 150 characters allowed") String courseName,
			@NotBlank(message = "Course code is required") String courseCode,
			@NotBlank(message = "Course Duration is required") String duration,
			@NotNull(message = "Course fee is required") BigDecimal fees,
			@Size(max = 500, message = "Max of 500 characters allowed") String description, boolean active) {
		super();
		this.id = id;
		this.courseName = courseName;
		this.courseCode = courseCode;
		this.duration = duration;
		this.fees = fees;
		this.description = description;
		this.active = active;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCourseCode() {
		return courseCode;
	}

	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public BigDecimal getFees() {
		return fees;
	}

	public void setFees(BigDecimal fees) {
		this.fees = fees;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	@Override
	public String toString() {
		return "CourseDTO [id=" + id + ", courseName=" + courseName + ", courseCode=" + courseCode + ", duration="
				+ duration + ", fees=" + fees + ", description=" + description + ", active=" + active + "]";
	}
    
    

   
}