package com.example.studentsrestapi.controller;

import java.util.Collection;
 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.studentsrestapi.service.StudentService;

import model.Student;

@RestController
@RequestMapping("/students")
public class Studentcontroller {

    @Autowired
    private StudentService service;

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return service.getStudent(id);
    }

    @GetMapping
    public Collection<Student> getAllStudents() {
        return service.getAllStudents();
    }
        @PutMapping("/{id}")
        public String updateStudent(
                @PathVariable int id,
                @RequestBody Student student) {
            return service.updateStudent(id, student);
        }

        // DELETE
        @DeleteMapping("/{id}")
        public String deleteStudent(@PathVariable int id) {
            return service.deleteStudent(id);
    }
}

