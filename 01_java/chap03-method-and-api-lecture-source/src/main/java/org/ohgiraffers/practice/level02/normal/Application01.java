package org.ohgiraffers.practice.level02.normal;

public class Application01 {
    public static void main(String[] args) {
        RandomMaker randomMaker = new RandomMaker();

        int random1 = randomMaker.generate();
        int random2 = randomMaker.generateInRange(50, 60);

        System.out.println("=== Q1 Answer ===");
        System.out.println("1 ~ 100 난수 : " + random1);
        System.out.println("50 ~ 60 난수 : " + random2);
    }
}
