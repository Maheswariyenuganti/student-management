package com.example.student_management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student_management.Model.Student;
import com.example.student_management.Repository.StudentRepository;

@Service
public class StudentService {
   @Autowired
    private StudentRepository repo;

    public Student saveStudent(Student s) {
        return repo.save(s);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public void deleteStudent(String id) {
        repo.deleteById(id);
    }
}
