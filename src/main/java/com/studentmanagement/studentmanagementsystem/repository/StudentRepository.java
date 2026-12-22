package com.studentmanagement.studentmanagementsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmanagement.studentmanagementsystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer> {

    List<Student> findByNameContaining(String name);

}
