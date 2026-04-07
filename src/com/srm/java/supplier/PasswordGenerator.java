package com.srm.java.supplier;

import java.util.function.Supplier;

public class PasswordGenerator {
    public static void main(String[] args) {
        String pwd = "";

        Supplier<Integer> digit = () -> (int)(Math.random() * 10);
        String s = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        Supplier<Character> character = () -> s.charAt((int)(Math.random() * 26));

        for (int i = 0; i < 8; i++) {
            if (i % 2 == 0) {
                pwd += character.get();
            } else {
                pwd += digit.get();
            }
        }

        System.out.println("Generated Password: " + pwd);
    }
}