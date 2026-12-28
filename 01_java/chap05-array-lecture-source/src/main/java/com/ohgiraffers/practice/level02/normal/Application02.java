package com.ohgiraffers.practice.level02.normal;

import java.util.Scanner;

public class Application02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] iarr1 = new int[3];

        System.out.print("첫 번째 배열 값을 입력하세요 : ");
        for (int i = 0; i < iarr1.length; i++) {
            iarr1[i] = sc.nextInt();
        }

        int[] iarr2 = iarr1;

        System.out.print("두 번째 배열 값 (복사 후) : ");
        for (int num : iarr2) {
            System.out.print(num + " ");
        }
    }
}
