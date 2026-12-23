package org.ohgiraffers.practice.level02.normal;

import java.util.Random;

public class RandomMaker {
    public int generate(){
        Random random = new Random();
        return random.nextInt(100) + 1;
    }

    public int generateInRange(int min, int max){
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }
}
