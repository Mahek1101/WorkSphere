package com.worksphere;

import com.worksphere.model.Employee;

public class Main {
    public static void main(String[] args) {

        Employee emp1 = new Employee();

        emp1.setEmployeeId(101);
        emp1.setName("Mahek Patel");
        emp1.setEmail("mahek@example.com");
        emp1.setDepartment("CyberSecurity");
        emp1.setAge(25);
        emp1.setYearsOfExperience(1.5);

        displayEmployee(emp1);

        Employee emp2 = new Employee(
                102,
                "Alex Smith",
                "alex@example.com",
                "Software Engineering"
        );
        emp2.setAge(24);
        emp2.setYearsOfExperience(0);

        displayEmployee(emp2);

        Employee emp3 = new Employee(
                103,
                "Sarah Johnson",
                "sarah@example.com",
                "Data Engineering"
        );
        emp3.setAge(28);
        emp3.setYearsOfExperience(3.5);

        displayEmployee(emp3);
    }
    public static void displayEmployee(Employee emp) {

        System.out.println("\nEmployee Details");
        System.out.println("-----------------");
        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Email: " + emp.getEmail());
        System.out.println("Department: " + emp.getDepartment());
        System.out.println("Age: " + emp.getAge());
        System.out.println("Experience: " + emp.getYearsOfExperience());
        System.out.println("Level: " + emp.getExperienceLevel());
        System.out.println("Age Category: " + emp.getAgeCategory());
        System.out.println("Bonus: " + emp.getBonusPercentage() + "%");
    }
}
