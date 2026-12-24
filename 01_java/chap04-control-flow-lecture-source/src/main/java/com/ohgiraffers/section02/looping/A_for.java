package com.ohgiraffers.section02.looping;

import java.util.Random;
import java.util.Scanner;

public class A_for {

    /*
    *  for((1)초기식; (2)조건식; (4)증감식;){
    *     (3) 조건식이 true일 때 반복 수행할 구문
    *  }
    *
    *  실행 순서 :
    *  1회전 : 1 -> 2 -> 3 -> 4
    *  2회전 이후 : 2 -> 3 -> 4
    *
    *  * 조건식이 false가 되는 순간 반복 종료
    * */

    /* 단순 for문 */
    public void testSimpleForStatement(){
        // 1 ~ 10 까지 차례대로 출력
        for(int i = 1; i <= 10; i++){
            System.out.println("출력 : " + i);
        }
    }

    /* 로또 번호 6개 생성 (중복 제거 x, 정렬 x) */
    public void testExample1(){
        Random rand = new Random(); // 랜덤 클래스

        for(int i = 1; i <= 6; i++){
            // 1 ~ 45사이 난수
            System.out.println("난수 : " + (rand.nextInt(45) + 1));
        }
    }

    /* 1부터 100까지의 합 */
    public void testForExample2(){
        int result = 0;
        for(int i = 1; i <= 100; i++){
            //result = result + i;
            result += i; // 1 ~ 100까지 sum 변수에 i 값을 누적
        }
        System.out.println("1부터 100까지 합계 : " + result);
    }

    /* 1부터 입력된 값 까지의 합*/
    public void testForExample3(){
        Scanner sc = new Scanner(System.in);

        System.out.print("숫자 입력 : ");
        int input = sc.nextInt();

        int sum = 0;
        for(int i = 1; i <= input; i++){
            sum += i;
        }
        System.out.println("합계 : " + sum);
    }

    /* 사용자로 부터 2개의 값을 입력 받아
    *  둘 중 작은 값 이상 큰 값 이하까지의 합 구하기
    */
    public void testForExample4(){
        Scanner sc = new Scanner(System.in);

        System.out.print("첫번째 숫자 입력 : ");
        int first = sc.nextInt();

        System.out.print("두번째 숫자 입력 : ");
        int second = sc.nextInt();

        // 최대 최소 구하기 - 방법 1
        int min = 0;
        int max = 0;

        if(first < second){
            min = first;
            max = second;
        }else{
            min = second;
            max = first;
        }

        int sum = 0;
        for(int i = min; i <= max; i++){
            sum += i;
        }
        System.out.println("합계 : " + sum);
    }

    public void testForExample5(){
        Scanner sc = new Scanner(System.in);

        System.out.print("첫번째 숫자 입력 : ");
        int first = sc.nextInt();

        System.out.print("두번째 숫자 입력 : ");
        int second = sc.nextInt();

        // 최대 최소 구하기 - 방법 2(Java API - Math
        int min = Math.min(first, second);
        int max = Math.max(first, second);

        int sum = 0;
        for(int i = min; i <= max; i++){
            sum += i;
        }
        System.out.println("합계 : " + sum);
    }
}
