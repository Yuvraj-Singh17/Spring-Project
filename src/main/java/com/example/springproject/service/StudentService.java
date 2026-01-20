package com.example.springproject.service;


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
}
