package com.srm.java.lambda;

public class CalculatorMain {
    static void main() {
        Calculator addition =(a, b)-> System.out.println("The sum of a and b is: " + (a+b));
        addition.calculator(10,20);

        Calculator subtraction=(a,b)-> System.out.println("The difference of two number is: "+(a-b));
        subtraction.calculator(10,20);

        Calculator multiplication=(int a,int b)-> System.out.println("The product of two number is: "+(a*b));
        multiplication.calculator(10,20);

        Calculator division=(int a,int b)-> System.out.println("The division of two number is: "+(a/b));
        division.calculator(10,20);

        Calculator modulus=(int a,int b)-> System.out.println("The modulus of two number is: "+(a%b));
        modulus.calculator(10,20);


        
    }

}
