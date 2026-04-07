package com.srm.java.function;

import java.util.Scanner;
import java.util.function.Function;

public class Solution {
    static void main() {
        Scanner sc = new Scanner(System.in);
        //getting the length of String
        Function<String ,Integer> function= (String s)->s.length();
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        int length=function.apply(name);
        System.out.println("The length of given string is:"+length);


        //get the square of number
        Function<Integer,Integer> function1=(num)->num*num;
        System.out.println("Enter integer value : ");
        int number=sc.nextInt();
        int square=function1.apply(number);
        System.out.println("The square number is: " +square);


        //convert into upperCase
        Function<String,String> function2=(str)->str.toUpperCase();
        System.out.println("Enter string value to convert it into uppercase");
        String str=sc.next();
        String upperCse=function2.apply(str);
        System.out.println("The uppercase string is: " +upperCse);


        //remove space from given string
        Function<String ,String> function3=(string)->string.replaceAll(" ","");
        System.out.println("Enter string to remove space from it...");
        String str1=sc.nextLine();
        String removeSpace=function3.apply(str1);
        System.out.println("The string after removal of space is: "+removeSpace);


        //find number of space present in a string
        Function<String ,Integer> function4=(s)->s.length()-s.replaceAll(" ","").length();
        System.out.println("Enter the String value ");
        String str2=sc.nextLine();
        int length2=function4.apply(str2);
        System.out.println("The number of space present in sentence is:"+length2);


    }

}
