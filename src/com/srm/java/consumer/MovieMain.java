package com.srm.java.consumer;

import java.util.ArrayList;
import java.util.function.Consumer;

public class MovieMain {
    static void main() {
        ArrayList<Movies> list=new ArrayList<>();

        list.add(new Movies("inception","leonardo","Elliot"));
        list.add(new Movies("Chava","vicky","Rasmika"));
        list.add(new Movies("Joker","Jon","zazie"));

        Consumer<Movies> consumer=(movies)->{
            System.out.println(movies.name);
            System.out.println(movies.hero);
            System.out.println(movies.heroine);
            System.out.println("-------------");
        };

        for(Movies movie:list){
            consumer.accept(movie);
        }
    }
}
