package com.example.student_management.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.student_management.Model.Student;
// import com.example.model.Student;

public interface StudentRepository extends MongoRepository<Student, String> {



    
}



