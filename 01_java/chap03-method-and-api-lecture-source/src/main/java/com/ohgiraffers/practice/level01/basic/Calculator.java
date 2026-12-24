package org.ohgiraffers.practice.level01.basic;

public class Calculator {
    public void checkMethod(int a, int b){
        System.out.println("sumTwoNumber 메서드 호출");
        sumTwoNumber(a, b);
        System.out.println("sumTwoNumber 메서드 종료");

        System.out.println("minusTwoNumber 메서드 호출");
        minusTwoNumber(a, b);
        System.out.println("minusTwoNumber 메서드 종료");

        System.out.println("multiTwoNumber 메서드 호출");
        multiTwoNumber(a, b);
        System.out.println("multiTwoNumber 메서드 종료");

        System.out.println("divideTwoNumber 메서드 호출");
        divideTwoNumber(a, b);
        System.out.println("divideTwoNumber 메서드 종료");
    }

    public int sumTwoNumber(int a, int b){
        return a + b;
    }

    public int minusTwoNumber(int a, int b){
        return a - b;
    }

    public int multiTwoNumber(int a, int b){
        return a * b;
    }

    public int divideTwoNumber(int a, int b){
        return a / b;
    }
}
