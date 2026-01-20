package com.example.springproject.repository;


import com.example.springproject.model.StudentModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository <StudentModel , String> {

}
