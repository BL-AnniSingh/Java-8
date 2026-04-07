package com.srm.java.lambda;

import java.util.Comparator;
import java.util.TreeSet;

public class StudentMain {
    static void main() {
        Comparator<Student> comName = (s1, s2) -> s1.firstName.compareTo(s2.firstName);
        TreeSet<Student> students = new TreeSet<>(comName);


        students.add(new Student(101, "Arun", "Kumar", 20, 9876543210L));
        students.add(new Student(102, "Bala", "Raj", 21, 9876543211L));
        students.add(new Student(103, "Charan", "Dev", 19, 9876543212L));
        students.add(new Student(104, "Deepak", "Sai", 22, 9876543213L));
        students.add(new Student(105, "Eshan", "Reddy", 20, 9876543214L));
        students.add(new Student(106, "Farhan", "Ali", 23, 9876543215L));
        students.add(new Student(107, "Gokul", "Krishna", 21, 9876543216L));
        students.add(new Student(108, "Hari", "Prasad", 22, 9876543217L));
        students.add(new Student(109, "Imran", "Khan", 20, 9876543218L));
        students.add(new Student(110, "Jai", "Surya", 19, 9876543219L));


        System.out.println("Based on Name: ");
        for (Student s : students) {
            System.out.println(s);
        }
        TreeSet<Student> comAge = new TreeSet<>(
                (s1, s2) -> Integer.compare(s1.age, s2.age)
        );

        comAge.addAll(students);
        for (Student s:students){
            System.out.println();
        }
    }
}
