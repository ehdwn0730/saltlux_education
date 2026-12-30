package com.ohgiraffers.section01.extend;

public class Application {
    public static void main(String[] args) {
        Car car = new Car();
        car.soundHorn();
        car.run();
        car.soundHorn();
        car.stop();


        System.out.println("======================");
        FireCar firecar = new FireCar();
        firecar.soundHorn();
        firecar.run();
        firecar.soundHorn();
        firecar.stop();
        firecar.sprayWater();


        System.out.println("======================");
        RacingCar racingCar = new RacingCar();
        racingCar.soundHorn();
        racingCar.run();
        racingCar.soundHorn();
        racingCar.stop();
        racingCar.useBooster();


        System.out.println("======================");
        F1Car f1Car = new F1Car();
        f1Car.run();
        f1Car.soundHorn();
        f1Car.useBooster();
        f1Car.stop();
    }
}
