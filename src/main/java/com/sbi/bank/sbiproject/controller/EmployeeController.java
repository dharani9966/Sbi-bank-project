package com.sbi.bank.sbiproject.controller;

import com.sbi.bank.sbiproject.model.Employee;
import com.sbi.bank.sbiproject.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {


    private Logger logger= LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/all")
    public  List<Employee> getAllEmployeeDetails() {

        logger.info("getAllEmployeeDetails - started");
        List<Employee> employeeList = employeeService.getAllEmployeeDetails();
        logger.info("getAllEmployeeDetails - end");
        return employeeList;
    }

    @PostMapping("/create")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee)
    {
        return new ResponseEntity<>(employeeService.createEmployee(employee), HttpStatus.CREATED);
    }

    @GetMapping("/{employeeId}")
    public  ResponseEntity<Employee> getEmployeeById(@PathVariable("employeeId") Integer empId)
    {
        logger.info("getEmployeeById - started");
        return ResponseEntity.ok(employeeService.getEmployeeById(empId));

    }

    @PutMapping("/update/{empId}")
    public ResponseEntity<Employee>createEmployee(@PathVariable("empId") Integer employeeId,@RequestBody Employee updateEmployee)
    {
        return ResponseEntity.ok(employeeService.updateEmployee(employeeId,updateEmployee));
    }

    @DeleteMapping("/delete/{empId}")
    public ResponseEntity <String> deleteEmployee(@PathVariable("empId") Integer employeeId)
    {
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.ok("Employee record is deleted sucessfully for the Id ::" +employeeId);
    }

    @GetMapping("/requestParam")
    public ResponseEntity<Employee> getEmployeeByIdUsingRequestParam(@RequestParam(name="empNo") Integer empNo)
    {
        logger.info("getEmployeeById using RequestParam - started");
        return ResponseEntity.ok(employeeService.getEmployeeById(empNo));
    }

}
