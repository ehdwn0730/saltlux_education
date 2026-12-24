package org.ohgiraffers.practice.level02.normal;

import java.util.Random;

public class RandomMaker {
    public int generate(){
        /* Math 사용하지 않고 생성 */
        // Random random = new Random();
        // return random.nextInt(100) + 1;
        return (int)(Math.random() * 100) + 1;
    }

    public int generateInRange(int min, int max){
        /* Math 사용하지 않고 생성 */
        // Random random = new Random();
        // return random.nextInt(max - min + 1) + min;
        return (int)(Math.random() * (max - min + 1)) + min;
    }
}
