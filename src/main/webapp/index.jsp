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
        StudentService service = AppContext.getInstance().getBean("studentService", StudentService.class);
        for(Student student : service.getStudents()){
            out.println(student.getName()+":"+student.getId());
        }
    %>
</body>
</html>
