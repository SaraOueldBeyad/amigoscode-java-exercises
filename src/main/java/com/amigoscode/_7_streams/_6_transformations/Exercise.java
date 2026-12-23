package com.amigoscode._7_streams._6_transformations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Exercise {
    private static final List<List<String>> arrayListOfNames = List.of(
            List.of("Mariam", "Alex", "Ismail"),
            List.of("John", "Alesha", "Andre"),
            List.of("Susy", "Ali")
    );

    void setUp() {
        System.out.println(arrayListOfNames);
    }

    static public List<String> withoutFlatMap() throws Exception {
        // [Mariam, Alex, Ismail, John, Alesha, Andre, Susy, Ali]
        List<String> list= new ArrayList<>();
        for (List<String> names : arrayListOfNames){
            list.addAll(names);
        }
        return list;
    }

    static void main() throws Exception {
        System.out.println(withoutFlatMap().stream().toList());
    }
}
