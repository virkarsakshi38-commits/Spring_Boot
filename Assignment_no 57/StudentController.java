package com.marvellous.student.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RESTController
public class StudentController
{

    @GetMapping("/students/hello")
    public String welcome() {
        return "Welcome to Marvellous Student API";
    }


    @GetMapping("/students/{id}")
    public String getStudent(@PathVairable int id)
    {
        return "Student id: " + id;
    }
}
