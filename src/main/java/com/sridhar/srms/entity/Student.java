package com.sridhar.srms.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * A student academic record. The roll number is the natural primary key,
 * since results are looked up and updated by roll number.
 */
@Entity
@Table(name = "students")
public class Student {

    @Id
    @Column(name = "roll_no")
    private Integer rollNo;

    @Column(nullable = false)
    private String name;

    @Column
    private Integer marks;

    @Column
    private Double cgpa;

    public Student() {
    }

    public Student(Integer rollNo, String name, Integer marks, Double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.cgpa = cgpa;
    }

    public Integer getRollNo() {
        return rollNo;
    }

    public void setRollNo(Integer rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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
