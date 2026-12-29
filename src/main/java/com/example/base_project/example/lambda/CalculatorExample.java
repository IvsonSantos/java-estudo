package com.example.base_project.example.lambda;

public class CalculatorExample {

    static void main() {
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        Calculator divide = (a, b) -> a / b;

        System.out.println("Addition: " + add.calculate(5, 3));
        System.out.println("Multiplication: " + multiply.calculate(5, 3));
        System.out.println("Division: " + divide.calculate(6, 3));
    }
}
