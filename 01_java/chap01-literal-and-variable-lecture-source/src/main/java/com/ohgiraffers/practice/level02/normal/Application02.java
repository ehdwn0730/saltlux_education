package com.ohgiraffers.practice.level02.normal;

public class Application02 {
    public static void main(String[] args) {
        float languageScore = 80.5F;
        float mathScore = 50.6F;
        float englishScore = 70.8F;

        System.out.println("총점 : " + (int)(languageScore + mathScore + englishScore));
        System.out.println("평균 : " + (int)(languageScore + mathScore + englishScore) / 3);


    }
}
