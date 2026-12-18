package com.example.controller;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.example.service.StudentService;
import com.example.model.Student;
@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "https://student-management-frontend-omega-five.vercel.app")
public class StudentController {
	
	private final StudentService service;
	
	public StudentController(StudentService service) {
		this.service=service;
	}
	
	@GetMapping
	public List<Student> getAll() {
		return service.getAll();
	}
	
	/*
	@GetMapping("/naga")
	public String getNag() {
		return "my name is nagaraju";   //in browser my name is nagaraju
	}
	*/
	
	@GetMapping("/{id}")
	public Student getById(@PathVariable Integer id) {
		return service.getById(id);
	}
	
	@PostMapping
	public Student addStd(@RequestBody Student student){
		return service.saveStd(student);		
	}
	
	@DeleteMapping("/{id}")
	public void deleteStd(@PathVariable Integer id) {
		service.deleteStd(id);
	}
	
	// PUT
    @PutMapping("/{id}")
    public Student updateStd(
            @PathVariable Integer id,
            @RequestBody Student student) {

        return service.updateStd(id, student);
    }

    // PATCH
    @PatchMapping("/{id}")
    public Student patchStd(
            @PathVariable Integer id,
            @RequestBody Student student) {

        return service.patchStd(id, student);
    }
	
	
}
