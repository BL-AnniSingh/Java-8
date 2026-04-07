package com.srm.java.stream;

import java.util.List;
import java.util.stream.Collectors;

public class Customer {
    int id;
    String name;
    String email;
    List<Long> phno;


    public Customer(){

    }



    public Customer(int id, String name, String email, List<Long> phno) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phno = phno;
    }

    @Override
    public String toString() {
        return "Customer{ " +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phno=" + phno +
                '}';
    }

    public List<String> getAllName(List<Customer> customerList) {
        return customerList.stream().map(customer -> customer.name).collect(Collectors.toList() );
    }

    public List<Integer> getAllIds(List<Customer> customerList) {
        return customerList.stream().map(customer -> customer.id).collect(Collectors.toList());
    }

    public List<List<Long>> getAllPhno(List<Customer> customerList) {
        return customerList.stream().map(customer -> customer.phno).collect(Collectors.toList());
    }

    public List<Long> getAllPhnos(List<Customer> customerList) {
        return customerList.stream()
                .flatMap(customer -> customer.phno.stream())
                .collect(Collectors.toList());
    }
}
