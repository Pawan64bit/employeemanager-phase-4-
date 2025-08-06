package com.litmus7.employeemanager.EmployeeManagerUi;

import com.litmus7.employeemanager.Controller.EmployeeController;
import com.litmus7.employeemanager.Exception.EmployeeException;
import com.litmus7.employeemanager.Models.Employee;
import com.litmus7.employeemanager.Response.Response;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException, FileNotFoundException, IOException, ClassNotFoundException, EmployeeException {
        EmployeeController controller = new EmployeeController();

        String filePath = "com/litmus7/employees.csv";


        Response<String> insertResponse = controller.insertEmployees(filePath);
        System.out.println(insertResponse.getMessage());

        Response<String> deleteResponse = controller.deleteEmployee("101");
        System.out.println(deleteResponse.getMessage());

        String[] updatedEmployee ={
            "102",
            "Akhil",
            "Sharma",
            "akhil.sharma@example.com",
            "9876543210",
            "cse",
            "65000",
            "2023/05/10"
        };

        Response<String> updateResponse = controller.updateEmployee(updatedEmployee);
        System.out.println(updateResponse.getMessage());

        // Fetch a specific employee by ID
        Response<Employee> employeeResponse = controller.getEmployeeById("102");
        if (employeeResponse.isSuccess()) {
            Employee emp = employeeResponse.getData();
            System.out.println("Employee Details:");
            System.out.println("ID: " + emp.getEmpId());
            System.out.println("Name: " + emp.getFirstName() + " " + emp.getLastName());
            System.out.println("Email: " + emp.getEmail());
            System.out.println("Phone: " + emp.getPhone());
            System.out.println("Dept: " + emp.getDepartment());
            System.out.println("Salary: " + emp.getSalary());
            System.out.println("Join Date: " + emp.getJoinDate());
        } else {
            System.out.println("Failed to fetch employee: " + employeeResponse.getMessage());
        }

        // Fetch all employees
        Response<List<Employee>> allEmployeesResponse = controller.getAllEmployees();

        if (allEmployeesResponse.isSuccess()) {
            System.out.println("\n--- All Employees ---");
            for (Employee emp : allEmployeesResponse.getData()) {
                System.out.println("ID: " + emp.getEmpId() +
                        ", Name: " + emp.getFirstName() + " " + emp.getLastName() +
                        ", Email: " + emp.getEmail() +
                        ", Phone: " + emp.getPhone() +
                        ", Dept: " + emp.getDepartment() +
                        ", Salary: " + emp.getSalary() +
                        ", Join Date: " + emp.getJoinDate());
            }
        } else {
            System.out.println(allEmployeesResponse.getMessage());
        }
    }
}
