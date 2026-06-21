package com.sridhar.srms.repository;

import com.sridhar.srms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link Student}. Provides CRUD operations
 * out of the box, keyed by the student's roll number.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
