package com.srm.java.stream;

import java.util.List;
import java.util.stream.Collectors;

public class Student {
    int id;
    String name;
    double score;

    public Student() {}

    public Student(int id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{ " +
                "id=" + id +
                ", name='" + name + '\'' +
                ", score=" + score +
                '}';
    }



    public List<Student> sortById(List<Student> studentList) {
        return studentList.stream()
                .sorted((s1, s2) -> Integer.compare(s1.id, s2.id))
                .collect(Collectors.toList());
    }

    public List<Student> sortByName(List<Student> studentList) {
        return studentList.stream()
                .sorted((s1, s2) -> s1.name.compareTo(s2.name))
                .collect(Collectors.toList());
    }

    public List<Student> sortByMarks(List<Student> studentList) {
        studentList.stream().sorted((s1,s2)->Double.compare(s1.score,s2.score));
        return studentList;
    }
}
