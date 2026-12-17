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
import org.springframework.web.bind.annotation.DeleteMapping;

import com.example.service.StudentService;

import jakarta.validation.Valid;

import com.example.dto.StudentPatchDTO;
import com.example.dto.StudentRequestDTO;
import com.example.dto.StudentResponseDTO;
import com.example.model.Student;
@RestController
@RequestMapping("/students")
public class StudentController {
	
	private final StudentService service;
	
	public StudentController(StudentService service) {
		this.service=service;
	}
	
	@GetMapping("/{id}")
	public StudentResponseDTO getById(@PathVariable Integer id) {
	    return service.getStudentDTO(id);
	}

	@GetMapping("/all")
	public List<StudentResponseDTO> getAll() {
	    return service.getAll();
	}
	
	@PostMapping
	public Student addStd(@Valid @RequestBody StudentRequestDTO requestDTO) {
	    return service.saveStudent(requestDTO);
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
    
    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(
            @PathVariable Integer id,
            @Valid @RequestBody StudentRequestDTO requestDTO) {

        return service.updateStudent(id, requestDTO);
    }
    
    
    @PatchMapping("/{id}")
    public StudentResponseDTO patchStudent(
            @PathVariable Integer id,
            @RequestBody StudentPatchDTO patchDTO) {

        return service.patchStudent(id, patchDTO);
    }
	
	
}
