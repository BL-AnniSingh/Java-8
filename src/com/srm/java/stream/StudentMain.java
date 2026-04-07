package com.srm.java.stream;

import java.util.ArrayList;
import java.util.List;

public class StudentMain {
    static void main() {
        Student s=new Student();
        List<Student> studentList=new ArrayList<Student>();
        studentList.add(new Student(1,"Anni ",90.8));
        studentList.add(new Student(12,"Alen",40.9));
        studentList.add(new Student(30,"Rajesh",60.0));
        studentList.add(new Student(14,"Ram",100.0));
        studentList.add(new Student(15,"Sita",100.0));

        System.out.println("Before sort");
        studentList.stream().forEach(System.out::println);

        System.out.println("Sort the list based on id");
        List<Student> sortById=s.sortById(studentList);
        sortById.stream().forEach(System.out::println);

        System.out.println("Sort the list based on name");
        List<Student> sortByName=s.sortByName(studentList);
        sortByName.stream().forEach(System.out::println);

        System.out.println("Sort the list based on marks");
        List<Student> sortByMarks=s.sortByMarks(studentList);
        sortByMarks.stream().forEach(System.out::println);


    }
}
