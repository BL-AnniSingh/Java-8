package com.srm.java.stream;

import java.util.ArrayList;

public class Demo {
    static void main() {
        ArrayList<String > al = new ArrayList<>();
        al.add("Ananya");
        al.add("Anushaka");
        al.add("AnniSingh");
        al.add("KhushiSingh");
        al.add("NitishSingh");

        System.out.println("---Original ArrayList---");
        System.out.println(al);

        System.out.println("----Arraylist after modification");
        al.stream().filter(str->str.length()>8).forEach(System.out::println);


    }
}
