package com.srm.java.ref;

import java.util.function.Supplier;

public class StudentMain {
    static void main() {
        //Using lambda expression
        Supplier<Student> studentSupplier=()  -> new Student();
        Student student= studentSupplier.get();
        System.out.println(student);


        //Using constructor reference
        Supplier<Student>  studentSupplier1=Student :: new;
        Student student1=studentSupplier1.get();
        System.out.println(student1);
    }
}
