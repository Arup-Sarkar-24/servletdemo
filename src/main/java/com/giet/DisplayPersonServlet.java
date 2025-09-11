package com.giet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/displaypersonservlet")
public class DisplayPersonServlet extends HttpServlet {
    private PersonDAO dao;

    @Override
    public void init() {
        dao = new PersonDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Person> persons = dao.getAllPersons();
        request.setAttribute("persons", persons);
        RequestDispatcher rd = request.getRequestDispatcher("display.jsp");
        rd.forward(request, response);
    }
}
