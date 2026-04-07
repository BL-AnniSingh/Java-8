package com.srm.java.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Test {

    public List<String> getUpperCase(ArrayList<String> list) {
        return list.stream().map(name-> name.toUpperCase()).collect(Collectors.toList());
    }

    public List<String> getSortedList(ArrayList<String> list) {
        return list.stream().sorted().collect(Collectors.toList());
    }
}
