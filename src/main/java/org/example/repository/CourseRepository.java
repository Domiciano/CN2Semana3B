package org.example.repository;

import org.example.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public class CourseRepository {

    private ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

}
