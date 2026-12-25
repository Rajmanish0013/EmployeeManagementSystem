package com.ems.servlet;
import com.ems.model.Employee;
import com.ems.service.EmployeeService;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/editEmployee")
public class EditEmployeeServlet extends HttpServlet {
	private EmployeeService service = new EmployeeService();

	@Override
	protected void doGet(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    int id = Integer.parseInt(request.getParameter("employeeId"));
	    Employee emp = service.getEmployeeById(id);

	    if (emp == null) {
	        response.getWriter().println("Employee not found!");
	        return;
	    }

	    response.setContentType("text/html");
	    response.setCharacterEncoding("UTF-8");

	    PrintWriter out = response.getWriter();

	    out.println("<!DOCTYPE html>");
	    out.println("<html lang='en'>");
	    out.println("<head>");
	    out.println("<meta charset='UTF-8'>");
	    out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
	    out.println("<title>Edit Employee | EMS</title>");

	    out.println("<style>");
	    out.println("* { box-sizing: border-box; margin: 0; padding: 0; }");
	    out.println("body { font-family: Arial, sans-serif; background: #f3f6fb; color: #1e293b; min-height: 100vh; display: flex; justify-content: center; align-items: center; padding: 20px; }");
	    out.println(".edit-card { background: white; width: 100%; max-width: 520px; padding: 35px; border-radius: 14px; box-shadow: 0 8px 30px rgba(0,0,0,0.08); }");
	    out.println(".heading { margin-bottom: 25px; }");
	    out.println(".heading h2 { color: #172554; font-size: 26px; margin-bottom: 8px; }");
	    out.println(".heading p { color: #64748b; font-size: 14px; }");
	    out.println(".form-group { margin-bottom: 20px; }");
	    out.println("label { display: block; margin-bottom: 8px; font-weight: 600; font-size: 14px; }");
	    out.println("input { width: 100%; padding: 12px 14px; border: 1px solid #cbd5e1; border-radius: 7px; font-size: 15px; outline: none; }");
	    out.println("input:focus { border-color: #2563eb; box-shadow: 0 0 0 3px rgba(37,99,235,0.12); }");
	    out.println(".actions { display: flex; gap: 12px; margin-top: 25px; }");
	    out.println(".btn { flex: 1; padding: 12px; border: none; border-radius: 7px; text-align: center; text-decoration: none; font-size: 15px; font-weight: 600; cursor: pointer; }");
	    out.println(".save { background: #2563eb; color: white; }");
	    out.println(".save:hover { background: #1d4ed8; }");
	    out.println(".cancel { background: #e2e8f0; color: #334155; }");
	    out.println(".cancel:hover { background: #cbd5e1; }");
	    out.println("@media(max-width: 480px) { .edit-card { padding: 24px 18px; } }");
	    out.println("</style>");

	    out.println("</head>");
	    out.println("<body>");

	    out.println("<div class='edit-card'>");
	    out.println("<div class='heading'>");
	    out.println("<h2>Edit Employee</h2>");
	    out.println("<p>Update the employee details below.</p>");
	    out.println("</div>");

	    out.println("<form action='updateEmployee' method='post'>");

	    out.println("<input type='hidden' name='employeeId' value='" + id + "'>");

	    out.println("<div class='form-group'>");
	    out.println("<label>Employee Name</label>");
	    out.println("<input type='text' name='name' value='" + emp.getEmployeeName() + "' required>");
	    out.println("</div>");

	    out.println("<div class='form-group'>");
	    out.println("<label>Email Address</label>");
	    out.println("<input type='email' name='email' value='" + emp.getEmail() + "' required>");
	    out.println("</div>");

	    out.println("<div class='form-group'>");
	    out.println("<label>Salary</label>");
	    out.println("<input type='number' name='salary' value='" + emp.getSalary() + "' min='0' step='0.01' required>");
	    out.println("</div>");

	    out.println("<div class='actions'>");
	    out.println("<button type='submit' class='btn save'>Save Changes</button>");
	    out.println("<a href='index.html' class='btn cancel'>Cancel</a>");
	    out.println("</div>");

	    out.println("</form>");
	    out.println("</div>");

	    out.println("</body>");
	    out.println("</html>");
	}
}