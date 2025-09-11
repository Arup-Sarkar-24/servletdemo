package com.giet;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AddPersonServlet")
public class AddPersonServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String ageStr = request.getParameter("age");
        String address = request.getParameter("address");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        // Validation
        if (name == null || name.isEmpty() ||
            ageStr == null || ageStr.isEmpty() ||
            address == null || address.isEmpty() ||
            gender == null || gender.isEmpty() ||
            email == null || email.isEmpty() ||
            phone == null || phone.isEmpty()) {

            request.setAttribute("error", "All fields are required!");
            RequestDispatcher rd = request.getRequestDispatcher("registration.jsp");
            rd.forward(request, response);
            return;
        }

        int age = Integer.parseInt(ageStr);
        Person person = new Person(name, age, address, gender, email, phone);

        PersonDAO dao = new PersonDAO();
        dao.insertPerson(person);

        // ✅ Redirect so servlet will reload list
        response.sendRedirect("displaypersonservlet");
    }
}
