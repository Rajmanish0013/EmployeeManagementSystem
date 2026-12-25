package com.ems.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {

    private EmployeeService service = new EmployeeService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/plain;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String name = request.getParameter("employeeName");
        String email = request.getParameter("email");
        String salaryText = request.getParameter("salary");

        if (name == null || name.trim().isEmpty()
                || email == null || !email.contains("@")
                || salaryText == null || salaryText.trim().isEmpty()) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Please enter valid employee details.");
            return;
        }

        try {
            double salary = Double.parseDouble(salaryText);

            if (salary <= 0) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.println("Salary must be greater than zero.");
                return;
            }

            Employee emp = new Employee(0, name, email, salary);

            service.addEmployee(emp);

            out.println("Employee details submitted successfully.");

        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Please enter a valid salary.");
        }
    }
}
