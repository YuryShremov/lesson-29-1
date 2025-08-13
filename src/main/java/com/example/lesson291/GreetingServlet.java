package com.example.lesson291;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/greeting")
public class GreetingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        getServletContext().getRequestDispatcher("/pages/greeting.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");

        List<String> strings = List.of("Hello 1", "Hello 2", "Hello 3", "Hello 4", "Hello 5");

        req.setAttribute("strings", strings);

        String result = "Hello " + name + "!";

        req.setAttribute("message", result);

        getServletContext().getRequestDispatcher("/pages/greeting.jsp").forward(req, resp);
    }
}
