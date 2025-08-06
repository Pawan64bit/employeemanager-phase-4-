
package com.litmus7.employeemanager.Utils;

import com.litmus7.employeemanager.Models.Employee;

public class EmployeeConverter {

    public static Employee fromStringArray(String[] record) {
        return new Employee(
                record[0],
                record[1],
                record[2],
                record[3],
                record[4],
                record[5],
                Double.parseDouble(record[6]),
                record[7]
        );
    }
}
