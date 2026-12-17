package com.example.service;

import org.springframework.stereotype.Service;
import com.example.repository.StudentRepo;
import com.example.dto.StudentPatchDTO;
import com.example.dto.StudentRequestDTO;
import com.example.dto.StudentResponseDTO;
import com.example.exception.StudentNotFoundException;
import com.example.model.Student;
import java.util.List;

@Service
public class StudentService {
	private  final StudentRepo repo;
	
	public StudentService(StudentRepo repo) {
		this.repo=repo;
	}
	
	public List<StudentResponseDTO> getAll() {

	    List<Student> students = repo.findAll();

	    return students.stream()
	            .map(student -> convertToDTO(student))
	            .toList();
	}
	
	public StudentResponseDTO getStudentDTO(Integer id) {

	    Student student = repo.findById(id)
	            .orElseThrow(() -> new StudentNotFoundException(
	                    "Student not found with ID: " + id
	            ));

	    return convertToDTO(student);
	}
	
	public Student saveStd(Student student) {
		return repo.save(student);
	}
	
	public void deleteStd(Integer id) {
		repo.deleteById(id);
	}
	
	public Student updateStd(Integer id,Student student) {
		
		Student exists=repo.findById(id).orElse(null);
		
		if(exists !=null) {
			exists.setName(student.getName());
			exists.setCourse(student.getCourse());
			exists.setFee(student.getFee());
			return repo.save(exists);
		}
		return null;
	}

	public Student patchStd(Integer id, Student student) {

	    Student existing = repo.findById(id).orElse(null);

	    if (existing != null) {

	        if (student.getName() != null) {
	            existing.setName(student.getName());
	        }

	        if (student.getCourse() != null) {
	            existing.setCourse(student.getCourse());
	        }

	        if (student.getFee() != null) {
	            existing.setFee(student.getFee());
	        }

	        return repo.save(existing);
	    }

	    return null;
	}
	
	public StudentResponseDTO convertToDTO(Student student) {

	    StudentResponseDTO dto = new StudentResponseDTO();

	    dto.setId(student.getId());
	    dto.setName(student.getName());
	    dto.setCourse(student.getCourse());

	    return dto;
	}
	
	
	public Student saveStudent(StudentRequestDTO requestDTO) {

	    Student student = new Student();

	    student.setName(requestDTO.getName());
	    student.setCourse(requestDTO.getCourse());
	    student.setFee(requestDTO.getFee());

	    return repo.save(student);
	}
	
	
	public StudentResponseDTO updateStudent(Integer id, StudentRequestDTO requestDTO) {

	    Student student = repo.findById(id)
	            .orElseThrow(() -> new StudentNotFoundException(
	                    "Student not found with ID: " + id
	            ));

	    student.setName(requestDTO.getName());
	    student.setCourse(requestDTO.getCourse());
	    student.setFee(requestDTO.getFee());

	    Student updatedStudent = repo.save(student);

	    return convertToDTO(updatedStudent);
	}
	
	public StudentResponseDTO patchStudent(Integer id, StudentPatchDTO patchDTO) {

	    Student student = repo.findById(id)
	            .orElseThrow(() -> new StudentNotFoundException(
	                    "Student not found with ID: " + id
	            ));

	    if (patchDTO.getName() != null) {
	        student.setName(patchDTO.getName());
	    }

	    if (patchDTO.getCourse() != null) {
	        student.setCourse(patchDTO.getCourse());
	    }

	    if (patchDTO.getFee() != null) {
	        student.setFee(patchDTO.getFee());
	    }

	    Student updatedStudent = repo.save(student);

	    return convertToDTO(updatedStudent);
	}
	
	
}
