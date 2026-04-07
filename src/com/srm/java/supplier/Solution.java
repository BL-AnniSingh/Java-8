package com.srm.java.supplier;

import java.util.Date;
import java.util.function.Supplier;

public class Solution {
    static void main() {
        Supplier<Date> supplier=()->new Date();
        System.out.println(supplier.get());

    }
}
