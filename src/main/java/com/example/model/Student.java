package com.example.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "student")
public class Student {
	
	@Id
	private Integer id;
	private String name;
	private String course;
	private Double fee;
	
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
	
	
	public String toString() {
		
		return "[id: "+id+" name: "+name+" course: "+course+" fee: "+fee+"]";
	}
	

}
