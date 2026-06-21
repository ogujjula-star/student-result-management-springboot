package com.sridhar.srms.service;

import com.sridhar.srms.entity.Student;
import com.sridhar.srms.exception.ResourceNotFoundException;
import com.sridhar.srms.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getByRollNo(Integer rollNo) {
        return studentRepository.findById(rollNo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No result found for Roll No: " + rollNo));
    }

    @Override
    public Student updateMarks(Integer rollNo, Integer marks, Double cgpa) {
        Student student = getByRollNo(rollNo);
        student.setMarks(marks);
        student.setCgpa(cgpa);
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Integer rollNo) {
        Student student = getByRollNo(rollNo);
        studentRepository.delete(student);
    }
}
