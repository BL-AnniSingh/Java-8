package com.srm.java.consumer;

import java.util.function.Consumer;

public class Solution {
    static void main() {
        Consumer<Integer> consumer=( num)-> System.out.println(num*num);
        consumer.accept(10);

    }
}
