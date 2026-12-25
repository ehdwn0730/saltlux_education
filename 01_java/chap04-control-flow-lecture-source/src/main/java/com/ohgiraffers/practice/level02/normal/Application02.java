package com.ohgiraffers.practice.level02.normal;

import java.util.Scanner;

public class Application02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("체중(kg)을 입력하세요 : ");
        double weight = sc.nextDouble();

        System.out.print("신장(m)을 입력하세요 : ");
        double height = sc.nextDouble();

        double bmi = weight / (height * height);

        if (bmi < 20) {
            System.out.println("당신은 저체중입니다.");
        } else if (bmi < 25) {
            System.out.println("당신은 정상체중입니다.");
        } else if (bmi < 30) {
            System.out.println("당신은 과체중입니다.");
        } else if (bmi >= 30) {
            System.out.println("당신은 비만입니다.");
        }
    }
}
