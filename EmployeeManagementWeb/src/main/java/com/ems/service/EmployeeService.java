package com.ems.service;

import java.util.List;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;

public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    // 1. Add Employee
    public void addEmployee(Employee emp) {

        if (emp == null) {
            System.out.println("Employee cannot be null.");
            return;
        }

        if (emp.getEmployeeName() == null ||
            emp.getEmployeeName().trim().isEmpty()) {
            System.out.println("Employee name is required.");
            return;
        }

        if (emp.getEmail() == null ||
            !emp.getEmail().contains("@")) {
            System.out.println("Invalid email address.");
            return;
        }

        if (emp.getSalary() <= 0) {
            System.out.println("Salary must be greater than zero.");
            return;
        }

        dao.addEmployee(emp);
    }

    // 2. Display All Employees
    public List<Employee> getAllEmployees() {

        return dao.getAllEmployees();
    }

    // 3. Search Employee
    public Employee searchEmployee(int id) {

        if (id <= 0) {
            System.out.println("Invalid Employee ID.");
            return null;
        }

        return dao.getEmployeeById(id);
    }

    // 4. Update Employee Salary
    public void updateSalary(int id, double newSalary) {

        if (id <= 0) {
            System.out.println("Invalid Employee ID.");
            return;
        }

        if (newSalary <= 0) {
            System.out.println("Salary must be greater than zero.");
            return;
        }

        dao.updateSalary(id, newSalary);
    }

    // 5. Delete Employee
    public void deleteEmployee(int id) {

        if (id <= 0) {
            System.out.println("Invalid Employee ID.");
            return;
        }

        dao.deleteEmployee(id);
    }
    //update 
    public void updateEmployee(Employee emp) {
        dao.updateEmployee(emp);
    }
    
    public Employee getEmployeeById(int id) {
        return dao.getEmployeeById(id);
    }
}
