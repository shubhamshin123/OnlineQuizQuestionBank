package com.quiz.controller;

import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AddQuestionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String question = request.getParameter("question");
        String op1 = request.getParameter("option1");
        String op2 = request.getParameter("option2");
        String op3 = request.getParameter("option3");
        String op4 = request.getParameter("option4");
        String ans = request.getParameter("answer");

        Question q = new Question(0, question, op1, op2, op3, op4, ans);

        try {
            QuestionDAO.addQuestion(q);
            response.sendRedirect("ListQuestionServlet");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
