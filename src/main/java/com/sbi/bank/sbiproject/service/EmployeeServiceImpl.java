package com.sbi.bank.sbiproject.service;

import com.sbi.bank.sbiproject.dao.EmployeeDao;
import com.sbi.bank.sbiproject.exception.ResourceNotFoundException;
import com.sbi.bank.sbiproject.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private EmployeeDao employeeDao;


    @Override
    public List<Employee> getAllEmployeeDetails() {
        return employeeDao.findAll(Sort.by(Sort.Direction.ASC,"employeeNumber"));
    }

    @Override
    public Employee getEmployeeById(Integer empId) {
        return employeeDao.findById(empId)
                .orElseThrow(() ->new ResourceNotFoundException("Employee is not found with the given employee-ID ::"+empId));
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeDao.save(employee);
    }

    @Override
    public Employee updateEmployee(Integer empId, Employee updatedEmployee) {
        Employee employee = employeeDao.findById(empId)
                .orElseThrow(() ->new ResourceNotFoundException("Employee is not found with the given employee-ID ::"+empId));
        employee.setEmployeeName(updatedEmployee.getEmployeeName());
        employee.setEmployeeJob(updatedEmployee.getEmployeeJob());
        employee.setEmployeeMgr(updatedEmployee.getEmployeeMgr());
        employee.setEmployeeHireDate(updatedEmployee.getEmployeeHireDate());
        employee.setEmployeeSalary(updatedEmployee.getEmployeeSalary());
        employee.setEmployeeDeptNum(updatedEmployee.getEmployeeDeptNum());

        return employeeDao.save(employee) ;
    }

    @Override
    public void deleteEmployee(Integer empNumber) {
        Employee employee =employeeDao.findById(empNumber)
                .orElseThrow(() ->new ResourceNotFoundException("Employee is not found with the given employee-ID ::"+empNumber));

        employeeDao.delete(employee);
    }
}
