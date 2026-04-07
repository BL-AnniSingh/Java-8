package com.srm.java.supplier;

import java.util.function.Supplier;

public class GenerateOTP {
    static void main() {
        Supplier<String> supplier=()->{
            String otp="";
            for(int i=1;i<=6;i++){
                otp=otp+(int)(Math.random()*10);
            }
            return otp;

        };
    }
}
