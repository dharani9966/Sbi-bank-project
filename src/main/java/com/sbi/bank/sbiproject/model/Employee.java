package com.sbi.bank.sbiproject.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name="employee")
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    @Column(name = "empno")
    private Integer employeeNumber;
    @Column(name = "ename")
    private String employeeName;

    @Column(name = "job")
    private String employeeJob;

    @Column(name = "mgr")
    private Integer employeeMgr;

    @Temporal(TemporalType.DATE)
    @Column(name = "hiredate")
    private Date employeeHireDate;

    @Column(name = "sal")
    private Double employeeSalary;

    @Column(name = "deptno")
    private Integer employeeDeptNum;
}
