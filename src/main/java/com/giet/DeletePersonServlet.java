package com.giet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/DeletePersonServlet")
public class DeletePersonServlet extends HttpServlet {
    private PersonDAO dao;

    @Override
    public void init() {
        dao = new PersonDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String slStr = request.getParameter("sl");

        if (slStr != null) {
            int sl = Integer.parseInt(slStr);
            dao.deletePerson(sl);
        }

        // Redirect back to list after delete
        response.sendRedirect("displaypersonservlet");
    }
}
