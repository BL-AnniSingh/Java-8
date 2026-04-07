package com.srm.java.predicates;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class NumberChecker {
    static void main() {
        //number checking
        Predicate<Integer> isGreaterThanX= num -> num>10;
       boolean result= isGreaterThanX.test(12);
        System.out.println(result);
        //length of String checking
        Predicate<String> getLengthOfString=(String str)->str.length()<=5;
        boolean result1=getLengthOfString.test("Anni");
        System.out.println(result1);

        boolean result2=getLengthOfString.test("AnniSingh");
        System.out.println(result2);

        //checking collection is empty or not
        List<Integer> list=new ArrayList<>();
        Predicate<List> isCollectionEmpty=arrayList->arrayList.isEmpty();
        boolean result3=isCollectionEmpty.test(list);
        System.out.println(result3);

        list.add(10);
        list.add(20);
        Predicate<List> isEmptyCheaker=arrayList->arrayList.isEmpty();
        boolean result4=isEmptyCheaker.test(list);
        System.out.println(result4);


        List<String>  listOfName=new ArrayList<>();
        listOfName.add("Anni");
        listOfName.add("Khushi");
        listOfName.add("Nitish");
        listOfName.add("Rohit");
        listOfName.add("Ananya");
        listOfName.add("Alan");

        Predicate<String> isStartWithX=(String name)->name.charAt(0)=='A';
        System.out.println(" ---List of Name start A---");
        for(String name:listOfName){
            if(isStartWithX.test(name)){
                System.out.println(name);
            }
        }








    }
}
