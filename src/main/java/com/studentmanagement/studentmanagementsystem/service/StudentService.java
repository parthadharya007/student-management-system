package com.studentmanagement.studentmanagementsystem.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.studentmanagement.studentmanagementsystem.dto.StudentRequestDTO;
import com.studentmanagement.studentmanagementsystem.dto.StudentResponseDTO;
import com.studentmanagement.studentmanagementsystem.entity.Student;
import com.studentmanagement.studentmanagementsystem.exception.StudentNotFoundException;
import com.studentmanagement.studentmanagementsystem.repository.StudentRepository;
@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    public StudentResponseDTO addStudent(StudentRequestDTO studentRequestDto){
        Student student=new Student();
        student.setName(studentRequestDto.getName());
        student.setAge(studentRequestDto.getAge());
        Student savedstudent=studentRepository.save(student);
        StudentResponseDTO responseDTO=new StudentResponseDTO(savedstudent.getName(),
        savedstudent.getAge(),savedstudent.getId());
        return responseDTO;
        
    }
    public List<StudentResponseDTO> getALLStudents(){
        List<Student> students=studentRepository.findAll();
        List<StudentResponseDTO> dto=new ArrayList<>();
        for(Student student:students){
           StudentResponseDTO studentDTO=new StudentResponseDTO(student.getName(),student.getAge(),
           student.getId());
           dto.add(studentDTO);
        }
        return dto;
    }
    public StudentResponseDTO getStudentById(int id){
        Student student= studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Error student not found with id:" + id));
        StudentResponseDTO dto=new StudentResponseDTO(student.getName(),student.getAge(),student.getId());
    
        return dto;
    }
    
    public Student updateStudent(int id , Student updatedstudent){
        Optional<Student> existingstudent=studentRepository.findById(id);

        if(existingstudent.isPresent()){
            Student student=existingstudent.get();
            student.setName(updatedstudent.getName());
            student.setAge(updatedstudent.getAge());

            return studentRepository.save(student);
        }
        return null;
    }

    public void deleteStudent(int id){
        Optional<Student> findstudent=studentRepository.findById(id);
        if(findstudent.isPresent()){
            Student student=findstudent.get();
            studentRepository.delete(student);
        }
    }
    public List<Student> searchStudentByName(String name){
        return studentRepository.findByNameContaining(name);
    }
    public List<Student> getAllStudentsSorted(String sort){
        return studentRepository.findAll(Sort.by(sort));
    }
    public Page<Student> getPageStudent(int page, int size, String sort,String direction){
        Pageable pageable;
        if(direction.equals("desc")){    
        pageable=PageRequest.of(page,size,Sort.by(sort).descending());
        }
        else{
        pageable=PageRequest.of(page,size,Sort.by(sort));
        }
        return studentRepository.findAll(pageable);
    }
}
