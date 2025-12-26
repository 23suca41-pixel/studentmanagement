package com.example.stufrn.repository;

import com.example.stufrn.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // No need to add anything here for basic CRUD
}