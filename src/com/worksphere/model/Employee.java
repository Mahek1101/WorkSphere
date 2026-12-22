package com.worksphere.model;

import java.math.BigDecimal;

public class Employee {

    private int employeeId;
    private String name;
    private String email;
    private String department;
    private BigDecimal salary;
    private boolean isActive;
    private String phoneNumber;
    private int age;
    private double yearsOfExperience;

    public Employee() {
        System.out.println("Employee object created successfully");
    }

    public Employee(int employeeId, String name, String email, String department) {
        setEmployeeId(employeeId);
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.isActive = true;
    }

    public int getEmployeeId() {
        return employeeId;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getDepartment() {
        return department;
    }
    public int getAge() {
        return age;
    }
    public double getYearsOfExperience() {
        return yearsOfExperience;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException(
                    "Age cannot be negative"
            );
        }
        this.age = age;
    }
    public void setYearsOfExperience(double yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException (
                    "Years of Experience cannot be negative"
            );
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getExperienceLevel() {
        if (yearsOfExperience < 1) {
            return "fresher";
        }
        else if (yearsOfExperience < 3) {
            return "Junior";
        }
        else if (yearsOfExperience < 5) {
            return "Mid-Level";
        }
        else {
            return "Senior";
        }
    }

    public String getAgeCategory() {
        if (age < 18) {
            return "Underage";
        }
        else if (age < 30) {
            return "Young Adult";
        }
        else if (age < 50) {
            return "Adult";
        }
        else if (age < 60) {
            return "Mature Adult";
        }
        else {
            return "Senior";
        }
    }

    public int getBonusPercentage() {
        if (yearsOfExperience < 1) {
            return 0;
        }
        else if (yearsOfExperience < 3) {
            return 5;
        }
        else if (yearsOfExperience < 5) {
            return 10;
        }
        else {
            return 15;
        }
    }

    public void setEmployeeId(int employeeId) {
        if (employeeId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid ID"
            );
        }
        this.employeeId = employeeId;
    }
}