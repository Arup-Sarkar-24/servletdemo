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
        
        // Collect form data
        String name = request.getParameter("name");
        String ageStr = request.getParameter("age");
        String address = request.getParameter("address");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        
     // Validation (server-side)
        if (name == null || name.isEmpty() ||
            ageStr == null || ageStr.isEmpty() ||
            address == null || address.isEmpty() ||
            gender == null || gender.isEmpty() ||
            email == null || email.isEmpty() ||
            phone == null || phone.isEmpty()) {
            
            request.setAttribute("error", "All fields are required!");
            request.setAttribute("name", name);
            request.setAttribute("age", ageStr);
            request.setAttribute("address", address);
            request.setAttribute("email", email);
            request.setAttribute("phone", phone);
            request.setAttribute("gender", gender);

            RequestDispatcher rd = request.getRequestDispatcher("registration.jsp");
            rd.forward(request, response);
            return;
        }

        int age = Integer.parseInt(ageStr);
        
        // Create Person object
        Person person = new Person(name, age, address, gender, email, phone);
        
        // Call DAO to save to DB
        PersonDAO dao = new PersonDAO();
        dao.insertPerson(person);

     // Pass person to JSP
        request.setAttribute("person", person);
        RequestDispatcher rd = request.getRequestDispatcher("viewPerson.jsp");
        rd.forward(request, response);
    }
}

