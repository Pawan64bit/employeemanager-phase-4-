package com.litmus7.employeemanager.EmployeeServices;

import com.litmus7.employeemanager.DatabaseAccess.EmployeeDAO;
import com.litmus7.employeemanager.Exception.EmployeeException;
import com.litmus7.employeemanager.Models.Employee;

import java.util.List;

public class EmployeeManagerServices {
    private final EmployeeDAO dao = new EmployeeDAO();

    public boolean insertEmployees(List<Employee> employees) throws EmployeeException {
        boolean allSuccess = true;

        for (Employee emp : employees) {
            boolean result = dao.addEmployee(emp);
            if (!result) {
                allSuccess = false;
            }
        }

        return allSuccess;
    }

    public boolean updateEmployee(String[] record) throws EmployeeException{
        Employee emp = new Employee(record);
        return dao.updateEmployee(emp);
    }

    public boolean deleteEmployee(String empId) throws EmployeeException{
        return dao.deleteEmployee(empId);
    }

    public Employee getEmployeeById(String empId){
        return dao.getEmployeeById(empId);
    }

    public List<Employee> getAllEmployees() throws EmployeeException {
        return dao.getAllEmployees();
    }

    public boolean validateEmployeeData(String[] record) {
        try {
            if (record.length != 8) return false;

            Integer.parseInt(record[0]); 
            Double.parseDouble(record[6]); 
            java.sql.Date.valueOf(record[7]); 


            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
