package com.quiz.controller;

import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class UpdateQuestionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Question q = new Question(
                id,
                request.getParameter("question"),
                request.getParameter("option1"),
                request.getParameter("option2"),
                request.getParameter("option3"),
                request.getParameter("option4"),
                request.getParameter("answer")
        );

        try {
            QuestionDAO.updateQuestion(q);
            response.sendRedirect("ListQuestionServlet");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
