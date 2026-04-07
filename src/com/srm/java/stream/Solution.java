package com.srm.java.stream;

import java.util.ArrayList;
import java.util.stream.Stream;

public class Solution {
    static void main() {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(10);
        list.add(15);
        list.add(16);
        list.add(13);
        list.add(25);
        list.add(21);

        //printing list without using loop
        System.out.println(list);

        //printing list using loop
        for(int i:list)
        {
            System.out.print(i + " ");

        }
        System.out.println();

        //now filtering the list using conditional operator
        for (int num:list)
        {
            if(num%2==0)
                System.out.print(num + " ");
        }
        System.out.println();

        //now filtering the list using stream concept
        Stream<Integer> st=list.stream();
       Stream<Integer> evenNumberList= st.filter(num -> num%2==0);
        System.out.println(evenNumberList);
        evenNumberList.forEach(i->System.out.print(i+" "));
        System.out.println();

        //updated way
        list.stream().filter(num ->num%2==0).forEach(System.out::print);




    }
}
