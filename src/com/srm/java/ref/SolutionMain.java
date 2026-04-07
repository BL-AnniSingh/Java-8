package com.srm.java.ref;

public class SolutionMain {
    static void main() {
        SolutionInterface solutionInterface=Solution::run;
        solutionInterface.print();
    }
}
