package com.srm.java.predicates;

import java.util.ArrayList;
import java.util.function.Predicate;

public class EmployeeMain {
    public static void display(Predicate<Employee> p, ArrayList<Employee> emps){
        for(Employee e:emps){
            if(p.test(e)){
                System.out.println(e);
            }
        }
    }
    static void main() {
        ArrayList<Employee> empList=new ArrayList<>();
        empList.add(new Employee("Anni","Chennai","50000","Java Backend developer"));
        empList.add(new Employee("Khushi","Banglore","550000","Python Backend developer"));
        empList.add(new Employee("Nitish","Pune","150000","Manager"));
        empList.add(new Employee("Rohit","Chennai","50000","Java Backend developer"));

        //print the details of manager
        Predicate<Employee> managerDetails=(Employee emp)->emp.designation.equals("Manager");
        display(managerDetails, empList);

        //print employee salary <60k
        Predicate<Employee> salaryDetails=(Employee emp)->Integer.parseInt(emp.salary)<60000;
        display(salaryDetails,empList);

        //print employee location is bangalore
        Predicate<Employee> locationDeatils=(emp)->emp.location.equals("Banglore");
        display(locationDeatils,empList);

        //print manager and location
        Predicate<Employee> bangaloreManager=managerDetails.and(locationDeatils);
        display(bangaloreManager,empList);


    }
}
