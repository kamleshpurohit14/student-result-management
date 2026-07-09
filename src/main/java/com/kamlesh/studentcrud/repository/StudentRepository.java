package com.kamlesh.studentcrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kamlesh.studentcrud.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}