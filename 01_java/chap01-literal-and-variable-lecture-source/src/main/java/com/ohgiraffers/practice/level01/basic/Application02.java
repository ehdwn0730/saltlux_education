package com.ohgiraffers.practice.level01.basic;

public class Application02 {
    public static void main(String[] args) {
        float width = 12.5F;
        float height = 36.4F;

        float extent;
        float circum;

        extent = width * height;
        circum = (width + height) * 2;

        System.out.println("면적 : " + extent);
        System.out.println("둘레 : " + circum);

    }
}
