package com.quiz.controller;

import com.quiz.dao.QuestionDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class EditQuestionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            request.setAttribute("q", QuestionDAO.getById(id));
            request.getRequestDispatcher("edit-question.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
