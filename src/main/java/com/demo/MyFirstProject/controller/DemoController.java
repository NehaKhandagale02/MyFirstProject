package com.demo.MyFirstProject.controller;

import com.demo.MyFirstProject.entity.Student;
import com.demo.MyFirstProject.service.StudentService;
import com.demo.MyFirstProject.serviceImpl.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class DemoController {

    @Autowired
    StudentService studentService;

    @PostMapping("/saveStudent")
    public ResponseEntity<Student> saveStudent(@RequestBody Student student){

        System.err.println(student.toString());
        //call method in service and return student object
       Student st =  studentService.saveStudent(student);



        String msg =  "Data reached in spring boot application";
        return new ResponseEntity<>(st, HttpStatus.OK);

    }

    @GetMapping("/getMyName")
    public ResponseEntity<String> getMyName() {
        return new ResponseEntity<>("Neha INSTITUTE", HttpStatus.OK);

    }

    //api to get list of colour
    @GetMapping("/getColours")
    public ResponseEntity<List<String>> getColours(){

       List<String> colourList  = new ArrayList<>();
       colourList.add("Red");
        colourList.add("Blue");
        colourList.add("White");
        colourList.add("Black");

        return new ResponseEntity<>(colourList, HttpStatus.OK);
    }

    //employee list
    @GetMapping("/employees")
    public ResponseEntity<List<String>> getEmployees(){

        List<String> employeeList = new ArrayList<>();
        employeeList.add("Neha");
        employeeList.add("Aaditi");
        employeeList.add("Yash");
        employeeList.add("Jay");

        return new ResponseEntity<>(employeeList, HttpStatus.OK);
    }
    //to get Student

    @GetMapping("/student")
    public ResponseEntity<Student> getStudent(){
        Student s = new Student(101, "Ajay", "Pune");
        return new ResponseEntity<>(s, HttpStatus.OK);
    }




}
