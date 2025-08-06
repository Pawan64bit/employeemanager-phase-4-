package com.litmus7.employeemanager.Controller;

import com.litmus7.employeemanager.EmployeeServices.EmployeeManagerServices;
import com.litmus7.employeemanager.Models.Employee;
import com.litmus7.employeemanager.Utils.CSVReader;
import com.litmus7.employeemanager.Utils.EmployeeConverter;

import Exception.EmployeeException;

import com.litmus7.employeemanager.Response.Response;
import com.litmus7.employeemanager.Response.StatusCode;
import java.io.ObjectInputFilter;

import java.util.ArrayList;
import java.util.List;

public class EmployeeController {
    private final EmployeeManagerServices services = new EmployeeManagerServices();

    public Response<String> insertEmployees(String filePath) {
        List<String[]> rawData = CSVReader.readCSV(filePath);
        List<Employee> employees = new ArrayList<>();

        for (String[] record : rawData) {
            if (services.validateEmployeeData(record)) {
                Employee emp = EmployeeConverter.fromStringArray(record);
                employees.add(emp);
            } else {
                return new Response<>(StatusCode.FAILURE, "Validation failed for some records.");
            }
        }

        try {
            boolean success = services.insertEmployees(employees);

            if (success) {
                return new Response<>(StatusCode.SUCCESS, "All employees inserted successfully.");
            } else {
                return new Response<>(StatusCode.FAILURE, "Some employees failed to insert.");
            }
        } catch (EmployeeException e) {
            return new Response<>(StatusCode.ERROR, "An error occurred: " + e.getMessage());
        }
    }

    public Reponse<String> updateEmployee(String[] record){
        boolean success = services.updateEmployee(record);
        if (success) {
            return new Response<>(StatusCode.SUCCESS, "Employee updated successfully.");
        } else {
            return new Response<>(StatusCode.FAILURE, "Employee update failed.");
        }
    }

    public Response<String> deleteEmployee(String empId){
        boolean success = services.deleteEmployee(empId);
        if (success) {
            return new Response<>(StatusCode.SUCCESS, "Employee deleted successfully.");
        } else {
            return new Response<>(StatusCode.FAILURE, "Failed to delete employee.");
        }
    }

    public Response<Employee> getEmployeeById(String empId){
        Employee emp = services.getEmployeeById(empId);
        if (emp != null) {
            return new Response<>(StatusCode.SUCCESS, "Employee found.", emp);
        } else {
            return new Response<>(StatusCode.FAILURE, "Employee not found with ID: " + empId);
        }
    }

    public Response<List<Employee>> getAllEmployees() {
        List<Employee> employees = services.getAllEmployees();

        if (employees != null && !employees.isEmpty()) {
            return new Response<>(StatusCode.SUCCESS, "Employee list fetched successfully.", employees);
        } else {
            return new Response<>(StatusCode.FAILURE, "No employees found.");
        }
    }
}
