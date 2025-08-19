<%@ page import="org.example.app.AppContext" %>
<%@ page import="org.example.service.StudentService" %>
<%@ page import="org.example.model.Student" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
    <h1>Wiring</h1>
    <%
        StudentService studentService = AppContext.getInstance()
                .getBean("studentService", StudentService.class);


        for(Student student : studentService.getStudents()){
            out.println("<p>"+student.getName()+"</p>");
        }

    %>



    <h2>Hola mundo</h2>
    <form action="student" method="post">
        <input placeholder="Codigo" name="id">
        <input placeholder="Nombre" name="name">
        <input placeholder="ID del curso" name="courseId">
        <button>Crear</button>
    </form>
    <%

    %>
</body>
</html>
