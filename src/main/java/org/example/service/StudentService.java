package org.example.service;

import org.example.model.Student;
import org.example.repository.CourseRepository;
import org.example.repository.StudentRepository;

import java.util.ArrayList;

public class StudentService {


    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public void addStudent(Student student) {
        //Regla de no duplicidad
        if(studentRepository.getStudents().contains(student)){
            System.out.println("Esta duplocado, el dato no se registró");
        }else{
            studentRepository.addStudent(student);
        }
    }


    public ArrayList<Student> getStudents() {
        return studentRepository.getStudents();
    }
}
