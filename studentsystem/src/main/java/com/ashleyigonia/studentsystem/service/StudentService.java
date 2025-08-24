package com.ashleyigonia.studentsystem.service;

import com.ashleyigonia.studentsystem.model.Student;

import java.util.List;

public interface StudentService {
    public Student savedStudent(Student student);
    public List<Student> getAllStudents();
}
