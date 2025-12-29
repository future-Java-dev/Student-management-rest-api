package com.example.studentsrestapi.service;
import org.springframework.stereotype.Service;


import model.Student;

import java.util.*;

@Service
public class StudentService {
	private Map<Integer, Student> studentMap = new HashMap<>();

    public String addStudent(Student student) {
        studentMap.put(student.getId(), student);
        return "Student added";
    }

    public Student getStudent(int id) {
        return studentMap.get(id);
    }

    public Collection<Student> getAllStudents() {
        return studentMap.values();
    }

    public String updateStudent(int id, Student student) {
        studentMap.put(id, student);
        return "Student updated";
    }

    public String deleteStudent(int id) {
        studentMap.remove(id);
        return "Student deleted";
    }
}
