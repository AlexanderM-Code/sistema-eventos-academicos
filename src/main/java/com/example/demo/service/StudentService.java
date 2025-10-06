package com.example.demo.service;

import com.example.demo.entities.Event;
import com.example.demo.entities.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student enrollStudentInEvent(String studentId, Event event) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        student.addEvent(event);
        return student;
    }

    public List<Event> getStudentEvents(String studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return student.getEvents();
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
