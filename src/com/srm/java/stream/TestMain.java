package com.srm.java.stream;

import java.util.ArrayList;
import java.util.List;

public class TestMain {
    static void main() {
        ArrayList<String> list = new ArrayList();
        list.add("Nitish");
        list.add("Rohit");
        list.add("Anni");
        list.add("Khushi");
        list.add("Trump");

        Test t=new Test();
        List<String> upperCasName=t.getUpperCase(list);
        System.out.println("List before modification");
        System.out.println(list);

        System.out.println("List after modification");
        System.out.println(upperCasName);

        List<String> sortedList=t.getSortedList(list);
        System.out.println("Sorted list");
        System.out.println(sortedList);



    }
}
