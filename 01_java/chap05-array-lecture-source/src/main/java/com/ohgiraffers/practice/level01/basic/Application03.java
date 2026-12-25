package com.ohgiraffers.practice.level01.basic;

public class Application03 {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        int[] empty = new int[3];
        String[] names = new String[3];

        System.out.print("nums : ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("empty(int) : ");
        for (int num : empty) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("names(String) : ");
        for (String name : names) {
            System.out.print(name + " ");
        }
        System.out.println();
    }
}
