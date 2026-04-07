package com.srm.java.ref;

public class ExampleMain {
    static void main() {
        Example example = new Example();
        ExampleInterface exampleInterface=example::print;
        exampleInterface.display();
    }
}
