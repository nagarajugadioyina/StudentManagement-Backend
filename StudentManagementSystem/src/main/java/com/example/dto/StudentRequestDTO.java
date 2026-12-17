package com.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class StudentRequestDTO {

    @NotBlank(message = "Student name is required")
    @Size(min = 3, max = 30, message = "Name must contain 3 to 30 characters")
    private String name;

    @NotBlank(message = "Course is required")
    private String course;

    @NotNull(message = "Fee is required")
    @Positive(message = "Fee must be greater than zero")
    private Double fee;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Double getFee() {
        return fee;
    }

    public void setFee(Double fee) {
        this.fee = fee;
    }
}