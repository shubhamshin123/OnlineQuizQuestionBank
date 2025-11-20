package com.quiz.controller;

import com.quiz.dao.QuestionDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class ListQuestionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setAttribute("questions", QuestionDAO.getAllQuestions());
            request.getRequestDispatcher("list-questions.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
