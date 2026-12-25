package com.ohgiraffers.practice.level03.hard;

import java.util.Scanner;

public class Application04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("문자열 입력 : ");
        String str = sc.nextLine();

        System.out.print("문자 입력 : ");
        char target = sc.nextLine().charAt(0);

        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if(!((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'))) {
                System.out.println("영문자가 아닌 문자가 포함되어 있습니다.");
                return;
            }

            if (ch == target) {
                count++;
            }
        }
        System.out.println("포함된 갯수 : " + count + "개");
    }
}
