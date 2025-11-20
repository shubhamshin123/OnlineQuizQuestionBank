<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Add Question</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>

<body>
<div class="container">
    <h2>Add New Question</h2>

    <form action="AddQuestionServlet" method="post">

        <label>Question:</label>
        <input type="text" name="question" required>

        <label>Option 1:</label>
        <input type="text" name="option1" required>

        <label>Option 2:</label>
        <input type="text" name="option2" required>

        <label>Option 3:</label>
        <input type="text" name="option3" required>

        <label>Option 4:</label>
        <input type="text" name="option4" required>

        <label>Correct Answer:</label>
        <input type="text" name="answer" required>

        <button type="submit">Add Question</button>
    </form>

    <br>
    <a href="index.jsp">⬅ Back to Home</a>
</div>
</body>
</html>
