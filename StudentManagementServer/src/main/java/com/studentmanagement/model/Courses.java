package com.studentmanagement.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Courses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String courseName;

    @Column(unique = true, nullable = false)
    private String courseCode;

    @Column(nullable = false)
    private boolean active = true;

    private String duration;

    private BigDecimal fees;

    private String description;
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Entrollment> entrollments = new HashSet<>();


    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

	public Courses() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Courses(Integer id, String courseName, String courseCode, boolean active, String duration, BigDecimal fees,
			String description, Set<Entrollment> entrollments, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.courseName = courseName;
		this.courseCode = courseCode;
		this.active = active;
		this.duration = duration;
		this.fees = fees;
		this.description = description;
		this.entrollments = entrollments;
		this.createdAt = createdAt;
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

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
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

	public Set<Entrollment> getEntrollments() {
		return entrollments;
	}

	public void setEntrollments(Set<Entrollment> entrollments) {
		this.entrollments = entrollments;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "Courses [id=" + id + ", courseName=" + courseName + ", courseCode=" + courseCode + ", active=" + active
				+ ", duration=" + duration + ", fees=" + fees + ", description=" + description + ", entrollments="
				+ entrollments + ", createdAt=" + createdAt + "]";
	}

    
}