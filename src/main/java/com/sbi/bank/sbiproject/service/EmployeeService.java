package com.sbi.bank.sbiproject.service;

import com.sbi.bank.sbiproject.model.Employee;

import java.util.List;


public interface EmployeeService {
    List<Employee> getAllEmployeeDetails();

    Employee getEmployeeById(Integer empId);

    Employee createEmployee(Employee employee);

    Employee updateEmployee(Integer empId, Employee updatedEmployee);

    void deleteEmployee(Integer empNumber);
}
