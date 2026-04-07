package com.srm.java.lambda;

public class Student {
    int studentId;
    String firstName;
    String lastName;
    int age;
    long phno;

    public Student(int studentId, String firstName, String lastName, int age, long phno) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.phno = phno;
    }

    @Override
    public String toString() {
        return "Student { " +
                "studentId=" + studentId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", phno=" + phno +
                '}';
    }
}
