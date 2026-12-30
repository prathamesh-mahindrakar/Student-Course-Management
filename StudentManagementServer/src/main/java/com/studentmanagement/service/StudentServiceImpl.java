package com.studentmanagement.service;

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
import org.springframework.transaction.annotation.Transactional;

import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.model.Students;
import com.studentmanagement.repo.StudentRepo;


@Service
@Transactional
public class StudentServiceImpl implements StudentService{
	
	public static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);
	
	@Autowired
	private StudentRepo studentRepo;
	
	@Autowired
	private ModelMapper mapper;

	@Override
	public boolean existsByEmailIgnoreCase(String email) {
		// TODO Auto-generated method stub
		log.info("email from create student");
		
		return studentRepo.existsByEmailIgnoreCase(email);
	}

	@Override
	public StudentDTO createStudent(StudentDTO studentDTO) {
		

		Students students = mapper.map(studentDTO, Students.class);
		Students students2 = studentRepo.save(students);
		
		log.info("saving student data");
		
		return mapper.map(students2, StudentDTO.class);
	}

	@Override
	public Page<StudentDTO> getStudents(int page, int size) {
	    log.info("list of students from: {}", page);

	    PageRequest pageRequest =
	            PageRequest.of(page, size, Sort.Direction.DESC, "id");

	    return studentRepo.findByActiveTrue(pageRequest)
	            .map(students -> mapper.map(students, StudentDTO.class));
	}
	
	@Override
	@Transactional(readOnly = true)
	public StudentDTO getStudentById(Integer id) {
		Students students = studentRepo.findById(id).orElseThrow(()-> new RuntimeException("No Student Found"));
		return mapper.map(students, StudentDTO.class);
	}

	@Override
	public StudentDTO updateStudent(Integer id, StudentDTO studentDTO) {
		// TODO Auto-generated method stub
		Students students = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("No Student Found"));
		
		mapper.map(studentDTO, students);
		
		Students updatedStudents = studentRepo.save(students);
		
		return mapper.map(updatedStudents, StudentDTO.class);
	}

	@Override
	public boolean existsByEmailIgnoreCaseAndIdNot(String email, Integer id) {
		// TODO Auto-generated method stub
	    log.info("code from update page: {}, id: {}", email, id);
		
		return studentRepo.existsByEmailIgnoreCaseAndIdNot(email, id);
	}

	@Override
	public List<StudentDTO> getAllStudents() {
		// TODO Auto-generated method stub
		return studentRepo.findByActiveTrue().stream().map(student -> mapper.map(student, StudentDTO.class)).collect(Collectors.toList());
	}

	

	

}
