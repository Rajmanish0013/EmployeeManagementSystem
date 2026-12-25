package com.ems.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/getEmployeesJson")
public class GetEmployeesJsonServlet extends HttpServlet {

    private EmployeeService service = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        List<Employee> employees = service.getAllEmployees();

        PrintWriter out = response.getWriter();

        out.print("[");

        for (int i = 0; i < employees.size(); i++) {

            Employee emp = employees.get(i);

            out.print("{");

            out.print("\"employeeId\":" + emp.getEmployeeId() + ",");
            out.print("\"employeeName\":\"" + escape(emp.getEmployeeName()) + "\",");
            out.print("\"email\":\"" + escape(emp.getEmail()) + "\",");
            out.print("\"salary\":" + emp.getSalary());

            out.print("}");

            if (i < employees.size() - 1) {
                out.print(",");
            }
        }

        out.print("]");
        out.flush();
    }

    private String escape(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"");
    }
}