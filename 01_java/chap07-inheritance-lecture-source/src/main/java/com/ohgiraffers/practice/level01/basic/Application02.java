package com.ohgiraffers.practice.level01.basic;

public class Application02 {

    public static void main(String[] args) {

        Product[] products = new Product[3];
        products[0] = new Product("상품1", 1000);
        products[1] = new Product("상품2", 2000);
        products[2] = new Product("상품3", 3000);

        int total = 0;

        for (Product product : products) {
            total += product.price;
        }

        System.out.println("총 가격: " + total);

    }
}
