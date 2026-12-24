package com.ohgiraffers.practice.level01.basic;

import java.util.Scanner;

public class Application05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 하나 입력하세요 : ");
        int input = sc.nextInt();

        int sum = 0;
        for (int i = 2; i < input+1 ; i+=2) {
            sum += i;
        }
        System.out.println("1부터 " + input + "까지의 짝수의 합 : " + sum);
    }
}
