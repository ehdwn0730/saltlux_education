package org.ohgiraffers.practice.level03.hard;

import java.util.Scanner;

public class Application01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Q1 Input ===");
        System.out.print("첫 번째 정수 : ");
        int first = sc.nextInt();

        System.out.print("두 번째 정수 : ");
        int second = sc.nextInt();

        System.out.print("연산 기호(+, -, *, /) : ");
        char op = sc.next().charAt(0);

        System.out.println("=== Q1 Answer ===");

        int result = 0;
        switch (op){
            case '+':
                result = first + second;
                break;
            case '-':
                result = first - second;
                break;
            case '*':
                result = first * second;
                break;
            case '/':
                if (second == 0){
                    System.out.println("0 으로 나눌 수 없습니다.");
                }
                break;

            default:
                System.out.println("지원하지 않는 연산입니다.");
        }

        System.out.printf("%d %c %d = %d\n", first, op, second, result);
    }
}
