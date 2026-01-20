package com.example.springproject.controller;


import com.example.springproject.model.StudentModel;
import com.example.springproject.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentService  service;

    public StudentController(StudentService service){
        this.service = service;
    }
    // Create function API

    //Creating post mapping
    @PostMapping("add-student/")
    public StudentModel addStudent(@RequestBody StudentModel student){
        return service.addStudent(student);
    }
}
