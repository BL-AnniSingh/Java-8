package com.srm.java.predicates;

public class ThreadInnerDemo {
    static void main() {
        Runnable runnable=new Runnable() {
            @Override
            public void run() {
                for (int i=0; i<10;i++){
                    System.out.println("I am run method of runnable interface");
                }
            }
        };
    }
}
