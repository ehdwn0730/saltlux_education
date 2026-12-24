package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class B_nestedFor {

    /* 중첩 for문을 이용해서 출력하기
    * 1234
    * 1234
    * 1234
    *  */
    public void printTable(){
        for(int row = 1; row <= 3; row++){
            //1234 출력 - 한 행의 컬럼 값 출력
            for(int col = 1; col <= 4; col++){
                System.out.print(col);
            }
            System.out.println(); // 내용이 없는 println() == 줄바꿈
        }
    }

    /* 4321
    *  4321
    *  4321
    * */
    public void printTable2(){
        // 바깥 3번 반복
        for(int row = 1; row <= 3; row++){

            // 4321 출력 반복
            for(int col = 4; col >= 1; col--){
                System.out.print(col);
            }
            System.out.println();
        }
    }

    /* 구구단표 만들기 */
    public void printGuguDan(){
        // 2~9단
        for(int dan = 2; dan <= 9; dan++){
            System.out.println("=== " + dan + " 단" + " ===");
            // 2 * 1 = 2
            for(int i = 1; i <= 9; i++){
                System.out.println(dan + " * " + i + " = " + (dan * i));
            }
        }
    }

    /* 삼각형 모양으로 별 출력하기
    *
    *  *    -> 1번째 줄 1개
    *  **   -> 2번째 줄 2개
    *  ***  -> 3번째 줄 3개
    *  **** -> 4번째 줄 4개
    *  *****-> 5번째 줄 5개
    *
    * */
    public void printTriangleStar(){
        Scanner sc = new Scanner(System.in);
        System.out.print("출력하고 싶은 * 삼각형의 층 수 입력 : ");
        int floor = sc.nextInt();

        for(int row = 1; row <= floor; row++){ // 행 반복
            for(int col = 1; col <= row; col++){ // 열 반복
                System.out.print("*");
            }
            System.out.println(); // 줄바꿈
        }

    }

}
