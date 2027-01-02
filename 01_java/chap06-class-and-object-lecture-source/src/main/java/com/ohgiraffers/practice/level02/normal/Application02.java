package com.ohgiraffers.practice.level02.normal;

public class Application02 {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        int sumTwo = calculator.add(3, 5);
        int sumThree = calculator.add(1, 2, 3);

        System.out.printf("%d + %d = %d", 3, 5, sumTwo);
        System.out.println();
        System.out.printf("%d + %d + %d = %d", 1, 2, 3, sumThree);
    }
}
