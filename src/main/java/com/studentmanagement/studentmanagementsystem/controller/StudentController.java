package com.studentmanagement.studentmanagementsystem.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.studentmanagement.studentmanagementsystem.dto.StudentRequestDTO;
import com.studentmanagement.studentmanagementsystem.dto.StudentResponseDTO;
import com.studentmanagement.studentmanagementsystem.entity.Student;
import com.studentmanagement.studentmanagementsystem.service.StudentService;

import jakarta.validation.Valid;  
@RestController
public class StudentController {

    @Autowired
    private StudentService studentservice;

    @PostMapping("/students")
    public StudentResponseDTO addStudent(@Valid @RequestBody StudentRequestDTO studentRequestDto){
        return studentservice.addStudent(studentRequestDto);
    }

    @GetMapping("/students")
    public List<StudentResponseDTO> getAllStudents(){
        return studentservice.getALLStudents();
    }

    @GetMapping("/students/{id}")
    public StudentResponseDTO getStudentById(@PathVariable int id){
        return studentservice.getStudentById(id);
    }
    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id , @RequestBody Student updatedstudent){
        return studentservice.updateStudent(id,updatedstudent);
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable int id){
        studentservice.deleteStudent(id);
    }
    @GetMapping("/students/search")
    public List<Student> searchStudentByName(@RequestParam String name){
        return studentservice.searchStudentByName(name);
    }
    @GetMapping("/students/sort")
    public List<Student> getAllStudentsSorted(@RequestParam String sort){
        return studentservice.getAllStudentsSorted(sort);
    }
    @GetMapping(value="/students", params="page")
    public Page<Student> getPageStudent(@RequestParam int page, @RequestParam int size,  @RequestParam String sort,@RequestParam(defaultValue="asc") String direction){
        return studentservice.getPageStudent(page,size,sort,direction);
    }
    


}
