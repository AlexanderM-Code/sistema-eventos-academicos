package com.example.demo.controller;

import com.example.demo.entities.Event;
import com.example.demo.entities.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @PostMapping("/{studentId}/events")
    public Student enrollStudentInEvent(@PathVariable String studentId, @RequestBody Event event) {
        return studentService.enrollStudentInEvent(studentId, event);
    }

    @GetMapping("/{studentId}/events")
    public List<Event> getStudentEvents(@PathVariable String studentId) {
        return studentService.getStudentEvents(studentId);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}
