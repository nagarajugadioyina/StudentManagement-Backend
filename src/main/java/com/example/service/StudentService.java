package com.example.service;

import org.springframework.stereotype.Service;
import com.example.repository.StudentRepo;
import com.example.model.Student;
import java.util.List;

@Service
public class StudentService {
	private  final StudentRepo repo;
	
	public StudentService(StudentRepo repo) {
		this.repo=repo;
	}
	
	public List<Student> getAll() {
		return repo.findAll();
	}
	
	public Student getById(Integer id) {
		return repo.findById(id).orElse(null);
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
}
