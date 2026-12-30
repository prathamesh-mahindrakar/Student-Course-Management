package com.studentmanagement.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Entrollment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "student_id",nullable = false)
	private Students student;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "course_id",nullable = false)
	private Courses course;
	
	@Column(nullable = false)
	private LocalDateTime enrolledDate = LocalDateTime.now();

	public Entrollment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Entrollment(Integer id, Students student, Courses course, LocalDateTime enrolledDate) {
		super();
		this.id = id;
		this.student = student;
		this.course = course;
		this.enrolledDate = enrolledDate;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Students getStudent() {
		return student;
	}

	public void setStudent(Students student) {
		this.student = student;
	}

	public Courses getCourse() {
		return course;
	}

	public void setCourse(Courses course) {
		this.course = course;
	}

	public LocalDateTime getEnrolledDate() {
		return enrolledDate;
	}

	public void setEnrolledDate(LocalDateTime enrolledDate) {
		this.enrolledDate = enrolledDate;
	}

	@Override
	public String toString() {
		return "Entrollment [id=" + id + ", student=" + student + ", course=" + course + ", enrolledDate="
				+ enrolledDate + "]";
	}
	
	

}
