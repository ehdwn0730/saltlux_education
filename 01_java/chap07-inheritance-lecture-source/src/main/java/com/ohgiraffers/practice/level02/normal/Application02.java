package com.ohgiraffers.practice.level02.normal;

public class Application02 {

    public static void main(String[] args) {

        Athlete[] athletes = new Athlete[3];
        athletes[0] = new Athlete("선수1", 10);
        athletes[1] = new Athlete("선수2", 20);
        athletes[2] = new Athlete("선수3", 15);

        int highestRecord = athletes[0].record;

        for (Athlete athlete : athletes) {

            if (athlete.record > highestRecord) {
                highestRecord = athlete.record;
            }
        }

        System.out.println("최고 기록: " + highestRecord);

    }
}
