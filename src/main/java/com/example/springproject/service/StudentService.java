package com.example.springproject.service;

import java.util.*;
import com.example.springproject.model.StudentModel;
import com.example.springproject.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository repository;

    public StudentService(StudentRepository repository){
        this.repository = repository;
    }

    // C R E A T E .....

    public StudentModel addStudent(StudentModel student){
        return repository.save(student); // save is the new function coming from MongoRepository function..
    }

    // R E A D ......
    public List<StudentModel> getStudents(){
        return repository.findAll();
    }

    // U P D A T E ......
    public StudentModel updateStudent(String id , StudentModel student){
        StudentModel existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Student found"));
        existingStudent.setName(student.getName());
        existingStudent.setAge(student.getAge());
        existingStudent.setEmail(student.getEmail());

        return repository.save(existingStudent);
    }

    // D E L E T E .....
    public void deleteStudent(String id) {
        StudentModel existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Student found"));

        repository.delete(existingStudent);
    }

}
