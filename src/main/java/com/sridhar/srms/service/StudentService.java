package com.sridhar.srms.service;

import com.sridhar.srms.entity.Student;

import java.util.List;

/**
 * Business operations for managing student records.
 */
public interface StudentService {

    Student addStudent(Student student);

    List<Student> getAllStudents();

    Student getByRollNo(Integer rollNo);

    Student updateMarks(Integer rollNo, Integer marks, Double cgpa);

    void deleteStudent(Integer rollNo);
}
