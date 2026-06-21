package com.sridhar.srms.controller;

import com.sridhar.srms.dto.ApiResponse;
import com.sridhar.srms.dto.MarksUpdateRequest;
import com.sridhar.srms.dto.StudentRequest;
import com.sridhar.srms.entity.Student;
import com.sridhar.srms.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

/**
 * REST endpoints for student records.
 *
 * <ul>
 *   <li>POST   /api/students            - add a student (admin)</li>
 *   <li>GET    /api/students            - list all students (admin)</li>
 *   <li>GET    /api/students/{rollNo}   - look up a result by roll number (student)</li>
 *   <li>PUT    /api/students/{rollNo}/marks - update marks and CGPA (admin)</li>
 *   <li>DELETE /api/students/{rollNo}   - delete a student (admin)</li>
 * </ul>
 */
@RestController
@RequestMapping("/api/students")
@CrossOrigin
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody StudentRequest request) {
        Student student = new Student(request.getRollNo(), request.getName(),
                request.getMarks(), request.getCgpa());
        return new ResponseEntity<>(studentService.addStudent(student), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{rollNo}")
    public Student getByRollNo(@PathVariable Integer rollNo) {
        return studentService.getByRollNo(rollNo);
    }

    @PutMapping("/{rollNo}/marks")
    public Student updateMarks(@PathVariable Integer rollNo,
                               @Valid @RequestBody MarksUpdateRequest request) {
        return studentService.updateMarks(rollNo, request.getMarks(), request.getCgpa());
    }

    @DeleteMapping("/{rollNo}")
    public ResponseEntity<ApiResponse> deleteStudent(@PathVariable Integer rollNo) {
        studentService.deleteStudent(rollNo);
        return ResponseEntity.ok(new ApiResponse(true, "Student deleted successfully"));
    }
}
