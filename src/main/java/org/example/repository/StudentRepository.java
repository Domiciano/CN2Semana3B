package org.example.repository;

import org.example.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public class StudentRepository {

    private ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void initRepo(){
        students.add(new Student(
                "A001",
                "Melissa Hurtado",
                ""
        ));
        students.add(new Student(
                "A002",
                "Renzo Mosquera",
                ""
        ));
    }

}
