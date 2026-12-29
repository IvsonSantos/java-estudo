package com.example.base_project.example.lambda;

import java.util.function.BiPredicate;

public class BiPredicateExample {

    static void main() {
        BiPredicate<Integer, Integer> isGreaterThan = (a, b) -> a > b;
        BiPredicate<Integer, Integer> isEqualTo = (a, b) -> a.equals(b);

        System.out.println("Is 5 greater than 3? " + isGreaterThan.test(5, 3));
        System.out.println("Is 5 equal to 5? " + isEqualTo.test(5, 5));
    }
}
