package org.example.mhl.service;

import org.example.mhl.dao.EmployeeDAO;
import org.example.mhl.domain.Employee;

public class EmployeeService {

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    public Employee getEmploeeByIdAndPwd(String empId, String pwd) {

        Employee employee = employeeDAO.querySingle("SELECT * FROM emploee WHERE empId=? AND pwd=MD5(?)", Employee.class, empId, pwd);
        return employee;
    }
}
