package org.ohgiraffers.practice.level01.basic;

import java.util.Scanner;

public class Application01 {
    public static void main(String[] args) {
        Calculator cal = new Calculator();

        Scanner sc = new Scanner(System.in);

        System.out.print("첫번째 정수 입력 : ");
        int num = sc.nextInt();

        System.out.print("두번째 정수 입력 : ");
        int num2 = sc.nextInt();

        System.out.print("세번째 정수 입력 : ");
        int num3 = sc.nextInt();

        System.out.print("네번째 정수 입력 : ");
        int num4 = sc.nextInt();

        cal.checkMethod(num, num2);
        System.out.println("메소드 호출 완료");

        int answer1 = cal.sumTwoNumber(num, num2);
        System.out.printf("%d과 %d의 합 : %d\n", num, num2, answer1);

        int answer2 = cal.minusTwoNumber(num3, num4);
        System.out.printf("%d과 %d의 차 : %d\n", num3, num4, answer2);

        int answer3 = cal.multiTwoNumber(num3, num4);
        System.out.printf("%d과 %d의 곱 : %d\n", num3, num4, answer3);

        int answer4 = cal.divideTwoNumber(num3, num4);
        System.out.printf("%d과 %d의 나눈 후 몫 : %d\n", num3, num4, answer4);

    }
}
