package com.srm.java.function;

import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Predicate;

public class StudentMain {
    static void main() {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Anni", 90));
        students.add(new Student("khushi", 99));
        students.add(new Student("Nitish", 100));
        students.add(new Student("Rohit", 45));
        students.add(new Student("Bumrah", 60));

        Function<Student,String> function=student -> {
            int marks=student.marks;
            if(marks>=90){
                return "A [Distinction]";
            }
            else if(marks>=80){
                return "B [First class]";
            }
            else if(marks>=70)
            {
            return "C [Second class]";
            }
            else if(marks>=35){
                return "D[Average]";
            }
            else {
                return "F[Fails]";
            }
        };
        Predicate<Student> predicate=student->student.marks>=90;
        for(Student student:students){
            System.out.println("Name: "+student.name);
            System.out.println("Marks: "+student.marks);
            System.out.println("Student Grade: "+function.apply(student));
        }
    }
}
