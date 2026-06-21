package com.sridhar.srms.dto;

import javax.validation.constraints.NotNull;

/**
 * Payload for updating a student's marks and CGPA.
 */
public class MarksUpdateRequest {

    @NotNull(message = "Marks is required")
    private Integer marks;

    @NotNull(message = "CGPA is required")
    private Double cgpa;

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }

    public Double getCgpa() {
        return cgpa;
    }

    public void setCgpa(Double cgpa) {
        this.cgpa = cgpa;
    }
}
