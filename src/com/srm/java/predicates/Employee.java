package com.srm.java.predicates;

public class Employee {
    String name;
    String location;
    String salary;
    String designation;

    public Employee(String name, String location, String salary, String designation) {
        this.name = name;
        this.location = location;
        this.salary = salary;
        this.designation = designation;
    }

    @Override
    public String toString() {
        return "Employee{  " +
                "name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", salary='" + salary + '\'' +
                ", designation='" + designation + '\'' +
                '}';
    }
}
