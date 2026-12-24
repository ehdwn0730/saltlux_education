package com.ohgiraffers.practice.level01.basic;

import java.util.Scanner;

public class Application02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 하나 입력하세요 : ");
        int input = sc.nextInt();

        if (input % 2 == 0){
            System.out.println("짝수다.");
        }else{
            System.out.println("홀수다.");
        }
    }
}
