<%@page import="java.util.*, com.quiz.model.Question"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title>Question List</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>

<body>
<div class="container">
    <h2>All Questions</h2>

    <a class="action-btn edit-btn" href="add-question.jsp">➕ Add New Question</a>
    <br><br>

    <table>
        <tr>
            <th>ID</th>
            <th>Question</th>
            <th>Answer</th>
            <th>Edit</th>
            <th>Delete</th>
        </tr>

        <%
        List<Question> list = (List<Question>) request.getAttribute("questions");
        for (Question q : list) {
        %>

        <tr>
            <td><%=q.getId()%></td>
            <td><%=q.getQuestion()%></td>
            <td><%=q.getAnswer()%></td>

            <td>
                <a class="action-btn edit-btn" 
                   href="EditQuestionServlet?id=<%=q.getId()%>">Edit</a>
            </td>

            <td>
                <a class="action-btn delete-btn" 
                   href="DeleteQuestionServlet?id=<%=q.getId()%>">Delete</a>
            </td>
        </tr>

        <% } %>
    </table>

    <br>
    <a href="index.jsp">⬅ Back to Home</a>
</div>
</body>
</html>
