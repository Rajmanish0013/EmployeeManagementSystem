package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;
import com.ems.util.DBConnection;

public class EmployeeDAO {

    // 1. Add Employee
	public void addEmployee(Employee emp) {

	    String sql = "INSERT INTO employees "
	            + "(employee_name, email, salary) "
	            + "VALUES (?, ?, ?)";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, emp.getEmployeeName());
	        ps.setString(2, emp.getEmail());
	        ps.setDouble(3, emp.getSalary());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Employee added successfully!");
	        }

	    } catch (SQLException e) {
	        System.out.println("Error adding employee: " + e.getMessage());
	    }
	}
	
	public void updateEmployee(Employee emp) {

	    String sql = "UPDATE employees SET employee_name=?, email=?, salary=? WHERE employee_id=?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, emp.getEmployeeName());
	        ps.setString(2, emp.getEmail());
	        ps.setDouble(3, emp.getSalary());
	        ps.setInt(4, emp.getEmployeeId());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Employee updated successfully!");
	        } else {
	            System.out.println("Employee not found!");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

    // 2. Display All Employees
    public List<Employee> getAllEmployees() {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee emp = new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );

                employees.add(emp);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving employees: " + e.getMessage());
        }

        return employees;
    }

    // 3. Search Employee By ID
    public Employee getEmployeeById(int id) {

        String sql = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Employee(
                            rs.getInt("employee_id"),
                            rs.getString("employee_name"),
                            rs.getString("email"),
                            rs.getDouble("salary")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching employee: " + e.getMessage());
        }

        return null;
    }

    // 4. Update Employee Salary
    public void updateSalary(int id, double salary) {

        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating salary: " + e.getMessage());
        }
    }

    // 5. Delete Employee
    public void deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("Employee not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
        }
    }
    
    
}
