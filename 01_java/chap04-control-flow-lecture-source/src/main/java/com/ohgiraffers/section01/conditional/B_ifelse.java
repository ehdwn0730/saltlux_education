package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class B_ifelse {
    /* if - else 확인 */
    public void testSimpleIfElseStatement(){
        Scanner sc = new Scanner(System.in);

        System.out.print("정수 하나 입력 : ");
        int input = sc.nextInt();

        /* 홀짝 판별 */
        if(input % 2 == 0){ // 조건식이 true인 경우
            System.out.println("짝수");
        }else{ // 조건식이 false인 경우
            System.out.println("홀수");
        }
    }

    public void testNestedIfElseStatement(){
        Scanner sc = new Scanner(System.in);

        System.out.print("정수 하나 입력 : ");
        int input = sc.nextInt();

        /* 홀수, 짝수, 0 판별 */
        if(input % 2 == 0){ // 조건식이 true인 경우
            if(input == 0){
                System.out.println("0 입니다.");
            }else{
                System.out.println("짝수");
            }

        }else{ // 조건식이 false인 경우
            System.out.println("홀수");
        }
    }
}
