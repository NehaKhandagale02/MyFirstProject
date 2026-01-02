package com.demo.MyFirstProject.serviceImpl;

import com.demo.MyFirstProject.entity.Student;
import com.demo.MyFirstProject.repository.StudentRepository;
import com.demo.MyFirstProject.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

      @Autowired
      StudentRepository studentRepository;

    @Override
    public Student saveStudent(Student student) {

        System.err.println("Object in student service" +student);
        //logic
        Student savedStudent = studentRepository.save(student);

        return savedStudent;
    }
}
