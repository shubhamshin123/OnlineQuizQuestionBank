<%@page import="com.quiz.model.Question"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title>Edit Question</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>

<body>
<div class="container">
    <h2>Edit Question</h2>

    <%
    Question q = (Question) request.getAttribute("q");
    %>

    <form action="UpdateQuestionServlet" method="post">
        <input type="hidden" name="id" value="<%=q.getId()%>">

        <label>Question:</label>
        <input type="text" name="question" value="<%=q.getQuestion()%>" required>

        <label>Option 1:</label>
        <input type="text" name="option1" value="<%=q.getOption1()%>" required>

        <label>Option 2:</label>
        <input type="text" name="option2" value="<%=q.getOption2()%>" required>

        <label>Option 3:</label>
        <input type="text" name="option3" value="<%=q.getOption3()%>" required>

        <label>Option 4:</label>
        <input type="text" name="option4" value="<%=q.getOption4()%>" required>

        <label>Correct Answer:</label>
        <input type="text" name="answer" value="<%=q.getAnswer()%>" required>

        <button type="submit">Update</button>
    </form>

    <br>
    <a href="ListQuestionServlet">⬅ Back to List</a>
</div>
</body>
</html>
