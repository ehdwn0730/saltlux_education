package com.ohgiraffers.practice.level02.normal;

import java.util.Scanner;

public class Application01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 입력하세요 : ");
        int input = sc.nextInt();

        if (input >= 1 && input <= 10) {
            if (input % 2 == 0){
                System.out.println("짝수다.");
            } else {
                System.out.println("홀수다.");
            }
        } else {
            System.out.println("1~10 사이의 정수를 입력해야 합니다.");
        }
    }
}
