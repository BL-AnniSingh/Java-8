package com.srm.java.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Example {
    static void main() {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(19);
        al.add(20);
        al.add(15);
        al.add(40);
        al.add(53);


        List<Integer> l=getEven(al);
        System.out.println(l);

        System.out.println("Mutable list containing squares :"+getSquares(al));
    }

    private static List<Integer> getSquares(ArrayList<Integer> al) {
        return al.stream().map(num-> num*num).collect(Collectors.toList());

    }

    private static List<Integer> getEven(ArrayList<Integer> al) {
        return al.stream().filter(num->num%2==0).collect(Collectors.toList());

    }
}
