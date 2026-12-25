package com.ohgiraffers.practice.level03.hard;

import java.util.Scanner;

public class Application01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 정수 : ");
        int num1 = sc.nextInt();

        System.out.print("두 번째 정수 : ");
        int num2 = sc.nextInt();

        System.out.print("연산 기호를 입력하세요 : ");
        char op = sc.next().charAt(0);

        int result = switch (op) {
            case '+' -> num1 + num2;
            case '-' -> num1 - num2;
            case '*' -> num1 * num2;
            case '/' -> num1 / num2;
            case '%' -> num1 % num2;

            default -> {
                System.out.println("입력하신 연산은 없습니다. 프로그램을 종료합니다.");
                yield 0;
            }
        };
        System.out.printf("%d %c %d = %d\n", num1, op, num2, result);
    }
}
