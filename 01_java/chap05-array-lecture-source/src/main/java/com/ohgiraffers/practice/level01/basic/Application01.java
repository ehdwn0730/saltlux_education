package com.ohgiraffers.practice.level01.basic;

import java.util.Scanner;

public class Application01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];
        System.out.print("정수 5개를 입력하세요: ");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("저장된 값: ");
        for (int num : arr) {
            System.out.print(num + "");
        }
    }
}
