package com.srm.java.predicates;

import java.util.Scanner;
import java.util.function.Predicate;

public class UserMain {

    static void main() {
        Predicate<User> authentication=user -> user.userName.equalsIgnoreCase("Anni") && user.password.equals("Anni!@#$");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your userName ");
        String userName=sc.nextLine();
        System.out.println("Enter your password ");
        String password=sc.nextLine();

        User user=new User(userName,password);

        if(authentication.test(user))
        System.out.println("--Great--you are login successfully...");
        else{
            System.out.println("Incorrect credentials");
        }


    }
}
