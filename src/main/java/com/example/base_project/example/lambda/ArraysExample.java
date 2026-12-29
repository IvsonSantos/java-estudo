package com.example.base_project.example.lambda;

import java.util.Arrays;
import java.util.List;

public class ArraysExample {

    static void main() {

        List<String> list = Arrays.asList("one", "two", "three", "four", "five");

        list.stream()
            .map(name -> name.toUpperCase())
            .forEach(System.out::println);
    }
}
