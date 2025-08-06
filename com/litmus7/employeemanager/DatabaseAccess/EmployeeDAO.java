package com.litmus7.employeemanager.DatabaseAccess;

import com.litmus7.employeemanager.Models.Employee;
import com.litmus7.employeemanager.Utils.DBConnection;

import com.litmus7.employeemanager.Exception.EmployeeException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public boolean addEmployee(Employee emp) throws EmployeeException {
        String sql = "INSERT INTO employees (empId, firstname, lastname, email, phone, department, salary, joinDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, emp.getEmpId());
            stmt.setString(2, emp.getFirstName());
            stmt.setString(3, emp.getLastName());
            stmt.setString(4, emp.getEmail());
            stmt.setString(5, emp.getPhone());
            stmt.setString(6, emp.getDepartment());
            stmt.setDouble(7, emp.getSalary());
            stmt.setDate(8, Date.valueOf(emp.getJoinDate()));

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            throw new EmployeeException("Sql operation faced an error:" + e.getMessage());
        }
    }

    public boolean updateEmployee(Employee emp) throws EmployeeException {
        String query = "UPDATE employees SET firstname=?, lastname=?, email=?, phone=?, department=?, salary=?, joinDate=? WHERE empId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, emp.getFirstName());
            ps.setString(2, emp.getLastName());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getPhone());
            ps.setString(5, emp.getDepartment());
            ps.setDouble(6, emp.getSalary());
            ps.setDate(7, Date.valueOf(emp.getJoinDate()));
            ps.setInt(8, emp.getEmpId());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
           throw new EmployeeException("Sql operation faced an error:" + e.getMessage());
        }
    }

    public boolean deleteEmployee(int empId) throws EmployeeException {
        String query = "DELETE FROM employees WHERE empId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, empId);
            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            throw new EmployeeException("Sql operation faced an error:" + e.getMessage());
        }
    }

    public Employee getEmployeeById(int empId) throws EmployeeException {
        String query = "SELECT * FROM employees WHERE empId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                    rs.getInt("empId"),
                    rs.getString("firstname"),
                    rs.getString("lastname"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("department"),
                    rs.getDouble("salary"),
                    rs.getDate("joinDate")
                );
            }

        } catch (Exception e) {
            throw new EmployeeException("Sql operation faced an error:" + e.getMessage());
        }

        return null;
    }

    public List<Employee> getAllEmployees() throws EmployeeException {
        List<Employee> employees = new ArrayList<>();
        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Employee emp = new Employee(
                    rs.getInt("empId"),
                    rs.getString("firstname"),
                    rs.getString("lastname"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("department"),
                    rs.getDouble("salary"),
                    rs.getDate("joinDate")
                );
                employees.add(emp);
            }

        } catch (Exception e) {
            throw new EmployeeException("Sql operation faced an error:" + e.getMessage());
        }

        return employees;
    }
}
