package com.quiz.dao;

import java.sql.*;
import java.util.*;
import com.quiz.model.Question;

public class QuestionDAO {

    private static Connection getConnection() throws Exception {
    	Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/quizdb",
                "root",
                "root"
        );
    }

    // Add Question
    public static int addQuestion(Question q) throws Exception {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO questions(question,option1,option2,option3,option4,answer) VALUES(?,?,?,?,?,?)"
        );

        ps.setString(1, q.getQuestion());
        ps.setString(2, q.getOption1());
        ps.setString(3, q.getOption2());
        ps.setString(4, q.getOption3());
        ps.setString(5, q.getOption4());
        ps.setString(6, q.getAnswer());

        return ps.executeUpdate();
    }

    // View All
    public static List<Question> getAllQuestions() throws Exception {
        List<Question> list = new ArrayList<>();

        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM questions");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Question q = new Question(
                    rs.getInt("id"),
                    rs.getString("question"),
                    rs.getString("option1"),
                    rs.getString("option2"),
                    rs.getString("option3"),
                    rs.getString("option4"),
                    rs.getString("answer")
            );
            list.add(q);
        }

        return list;
    }

    // Get by ID
    public static Question getById(int id) throws Exception {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM questions WHERE id=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Question(
                    rs.getInt("id"),
                    rs.getString("question"),
                    rs.getString("option1"),
                    rs.getString("option2"),
                    rs.getString("option3"),
                    rs.getString("option4"),
                    rs.getString("answer")
            );
        }

        return null;
    }

    // Update
    public static int updateQuestion(Question q) throws Exception {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(
                "UPDATE questions SET question=?, option1=?, option2=?, option3=?, option4=?, answer=? WHERE id=?"
        );

        ps.setString(1, q.getQuestion());
        ps.setString(2, q.getOption1());
        ps.setString(3, q.getOption2());
        ps.setString(4, q.getOption3());
        ps.setString(5, q.getOption4());
        ps.setString(6, q.getAnswer());
        ps.setInt(7, q.getId());

        return ps.executeUpdate();
    }

    // Delete
    public static int deleteQuestion(int id) throws Exception {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM questions WHERE id=?");
        ps.setInt(1, id);

        return ps.executeUpdate();
    }
}
