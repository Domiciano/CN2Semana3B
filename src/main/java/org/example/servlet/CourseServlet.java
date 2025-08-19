package org.example.servlet;


import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

@WebServlet("/course")
public class CourseServlet extends HttpServlet {

    @Override
    public void init(ServletConfig config) throws ServletException {
    }
}
