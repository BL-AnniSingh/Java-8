package com.srm.java.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CustomerMain {
    public static void main(String[] args) {
        Customer customer = new Customer();

        List<Customer> customerList = new ArrayList<>();

        customerList.add(new Customer(1, "Anni Singh", "anni@gmail.com",
                Arrays.asList(9876543210L, 9123456780L)));

        customerList.add(new Customer(2, "Rahul Sharma", "rahul@gmail.com",
                Arrays.asList(9988776655L)));

        customerList.add(new Customer(3, "Priya Verma", "priya@gmail.com",
                Arrays.asList(9111222233L, 9000011111L)));

        customerList.add(new Customer(4, "Amit Kumar", "amit@gmail.com",
                Arrays.asList(8888888888L)));

        customerList.add(new Customer(5, "Sneha Reddy", "sneha@gmail.com",
                Arrays.asList(7777777777L, 7666666666L)));

        // Print all customers
        customerList.forEach(System.out::println);

        //Printing all the name of the list
        List<String>  names =customer.getAllName(customerList);
        names.forEach(System.out::println);

        //printing all the id from the list
        List<Integer> ids=customer.getAllIds(customerList);
        ids.forEach(System.out::println);


        //printing list of phone number from customerlist
 /*       List<List<Long>> phno=customer.getAllPhno(customerList);
        phno.forEach(System.out::println);*/

        //printing list of phno from customerlist
        List<Long> phnos=customer.getAllPhnos(customerList);
        phnos.forEach(System.out::println);
    }
}