package com.example.model;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import jakarta.persistence.OneToMany;
import java.util.List;
import java.util.ArrayList;



@Entity
@Table(name= "student")
public class Student {
	
	@Id
	private Integer id;
	
	@NotBlank(message="Student name is required")
	@Size(min=3,max=30,message ="name must contain 3 to 30 characters")
	private String name;
	
	@NotBlank(message="course is required")
	private String course;
	
	@NotNull(message="Fee is required")
	@Positive(message="Fee must be greater than zero")
	private Double fee;
	
	@OneToMany(mappedBy = "student")
	private List<Course> courses = new ArrayList<>();
	
	public void setId(Integer id) {
		this.id=id;
	}
	public Integer getId() {
		return id;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setCourse(String course) {
		this.course=course;
	}
	public String getCourse() {
		return course;
	}
	public void setFee(Double fee) {
		this.fee=fee;
	}
	public Double getFee() {
		return fee;
	}
	
	public List<Course> getCourses() {
	    return courses;
	}

	public void setCourses(List<Course> courses) {
	    this.courses = courses;
	}
	
	public String toString() {
		
		return "[id: "+id+" name: "+name+" course: "+course+" fee: "+fee+"]";
	}
	

}
