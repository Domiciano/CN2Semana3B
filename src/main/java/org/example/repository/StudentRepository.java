package org.example.repository;

import org.example.model.Student;

import java.util.ArrayList;

public class StudentRepository {

    private ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void initRepository() {
        students.add(new Student(
                "A001",
                "Alfa Alfa",
                "-1"
        ));
    }

}
