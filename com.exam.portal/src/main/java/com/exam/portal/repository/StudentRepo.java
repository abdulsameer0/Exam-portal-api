package com.exam.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.exam.portal.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

    Student findByEmail(String email);

}
