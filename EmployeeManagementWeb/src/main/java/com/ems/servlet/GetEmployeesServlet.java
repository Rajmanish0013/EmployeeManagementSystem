package com.ems.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

@WebServlet("/getEmployees")
public class GetEmployeesServlet extends HttpServlet {

    private EmployeeService service = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        List<Employee> employees = service.getAllEmployees();
        out.println("<h3>Total Employees: " + employees.size() + "</h3>");
        out.println("<html>");
        out.println("<head>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        

        out.println("<h2>Employee List</h2>");
        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Email</th><th>Salary</th><th>Update</th><th>Delete</th></tr>");

        for (Employee emp : employees) {
        	out.println("<tr>");

        	out.println("<td>" + emp.getEmployeeId() + "</td>");
        	out.println("<td>" + emp.getEmployeeName() + "</td>");
        	out.println("<td>" + emp.getEmail() + "</td>");
        	out.println("<td>" + emp.getSalary() + "</td>");

        	// Update button
        	out.println("<td>");
        	out.println("<form action='editEmployee' method='get'>");
        	out.println("<input type='hidden' name='employeeId' value='" + emp.getEmployeeId() + "'>");
        	out.println("<input type='hidden' name='name' value='" + emp.getEmployeeName() + "'>");
        	out.println("<input type='hidden' name='email' value='" + emp.getEmail() + "'>");
        	out.println("<input type='hidden' name='salary' value='" + emp.getSalary() + "'>");
        	out.println("<button type='submit'>Update</button>");
        	out.println("</form>");
        	out.println("</td>");

        	// Delete button
        	out.println("<td>");
        	out.println("<form action='deleteEmployee' method='post'>");
        	out.println("<input type='hidden' name='employeeId' value='" + emp.getEmployeeId() + "'>");
        	out.println("<button type='submit'>Delete</button>");
        	out.println("</form>");
        	out.println("</td>");

        	out.println("</tr>");
        }

        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
    }
}