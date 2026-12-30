package com.studentmanagement.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.studentmanagement.dto.CourseDTO;
import com.studentmanagement.dto.EnrollmentSummaryDTO;
import com.studentmanagement.dto.EntrollmentDTO;
import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.model.Courses;
import com.studentmanagement.model.Entrollment;
import com.studentmanagement.model.Students;
import com.studentmanagement.repo.CourseRepo;
import com.studentmanagement.repo.EntrollmentRepo;
import com.studentmanagement.repo.StudentRepo;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EnrollmentServiceImpl implements EntrollmentService {

	@Autowired
	private EntrollmentRepo entrollmentRepo;

	@Autowired
	private StudentRepo studentRepo;

	@Autowired
	private CourseRepo courseRepo;

	@Autowired
	private ModelMapper mapper;

	public static final Logger log = LoggerFactory.getLogger(EnrollmentServiceImpl.class);

	@Override
	public void enrollStudentToCourses(EntrollmentDTO entrollmentDTO) {
		// TODO Auto-generated method stub
		log.info("Request from enrollStudentToCourses");

		Students students = studentRepo.findById(entrollmentDTO.getStudentId())
				.orElseThrow(() -> new RuntimeException("Student not found"));

		for (Integer courseId : entrollmentDTO.getCourseIds()) {
			Courses courses = courseRepo.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));

			if (entrollmentRepo.existsByStudentIdAndCourseId(entrollmentDTO.getStudentId(), courseId)) {
				continue;
			}

			Entrollment entrollment = new Entrollment();
			entrollment.setStudent(students);
			entrollment.setCourse(courses);

			students.getEntrollments().add(entrollment);
			courses.getEntrollments().add(entrollment);

			entrollmentRepo.save(entrollment);

		}
	}

	@Override
	@Transactional(readOnly = true)
	public Page<EnrollmentSummaryDTO> getEnrolledStudents(int page, int size) {

		log.info("list of enrollStudentToCourses");

		PageRequest pageRequest = PageRequest.of(page, size, Sort.Direction.DESC, "id");

		return studentRepo.findEnrolledStudents(pageRequest).map(students -> {
			EnrollmentSummaryDTO enrollmentSummaryDTO = new EnrollmentSummaryDTO();
			enrollmentSummaryDTO.setStudentId(students.getId());
			enrollmentSummaryDTO.setStudentName(students.getFirstName() + " " + students.getLastName());
			enrollmentSummaryDTO.setEmail(students.getEmail());
			enrollmentSummaryDTO.setCourseCount(students.getEntrollments().size());

			BigDecimal totalFee = students.getEntrollments().stream()
					.map(enrollment -> enrollment.getCourse().getFees()).filter(fee -> fee != null)
					.reduce(BigDecimal.ZERO, BigDecimal::add);

			enrollmentSummaryDTO.setTotalFee(totalFee);
			return enrollmentSummaryDTO;
		});
	}

	@Override
	public EnrollmentSummaryDTO findEnrolledStudentCourseDetails(Integer studentId) {

		log.info("Fetching enrollment details for student ID: {}", studentId);

		return studentRepo.findEnrolledStudentCourseDetails(studentId).map(students -> {

			EnrollmentSummaryDTO enrollmentSummaryDTO = new EnrollmentSummaryDTO();

			enrollmentSummaryDTO.setStudentId(students.getId());

			enrollmentSummaryDTO.setStudentName(students.getFirstName() + " " + students.getLastName());

			enrollmentSummaryDTO.setEmail(students.getEmail());

			enrollmentSummaryDTO.setCourseCount(students.getEntrollments().size());

			BigDecimal totalFee = students.getEntrollments().stream()
					.map(enrollment -> enrollment.getCourse().getFees()).filter(fee -> fee != null)
					.reduce(BigDecimal.ZERO, BigDecimal::add);

			enrollmentSummaryDTO.setTotalFee(totalFee);

			List<CourseDTO> courseList = students.getEntrollments().stream().map(enrollment -> enrollment.getCourse())
					.map(course -> mapper.map(course, CourseDTO.class)).collect(Collectors.toList());

			enrollmentSummaryDTO.setCourseList(courseList);

			return enrollmentSummaryDTO;

		}).orElseThrow(() -> new RuntimeException("Student not found"));

	}

	@Override
	public List<EnrollmentSummaryDTO> getRecentlyEnrolledStudents() {
		log.info("list of recently enrollStudentToCourses");

		PageRequest pageRequest = PageRequest.of(0,5,Sort.Direction.DESC, "id");

		return studentRepo.findEnrolledStudents(pageRequest).map(students -> {
			EnrollmentSummaryDTO enrollmentSummaryDTO = new EnrollmentSummaryDTO();
			enrollmentSummaryDTO.setStudentId(students.getId());
			enrollmentSummaryDTO.setStudentName(students.getFirstName() + " " + students.getLastName());
			enrollmentSummaryDTO.setEmail(students.getEmail());
			enrollmentSummaryDTO.setCourseCount(students.getEntrollments().size());

			BigDecimal totalFee = students.getEntrollments().stream()
					.map(enrollment -> enrollment.getCourse().getFees()).filter(fee -> fee != null)
					.reduce(BigDecimal.ZERO, BigDecimal::add);

			enrollmentSummaryDTO.setTotalFee(totalFee);
			return enrollmentSummaryDTO;
		}).getContent();
	}

}
