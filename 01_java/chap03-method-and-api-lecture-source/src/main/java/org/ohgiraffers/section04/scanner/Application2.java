package org.ohgiraffers.section04.scanner;

import java.util.Scanner;

public class Application2 {
    public static void main(String[] args) {
        /* Scanner 사용 시 유의 사항
        *  1. 개행 문자를 남기는 메서드(next(), nextInt(), nextDouble(), ...) 뒤에
        *     nextLine()이 오면 입력을 넘어가는 문제
        * */

        Scanner sc = new Scanner(System.in);
        System.out.print("정수 입력 : ");
        int num = sc.nextInt();
        sc.nextLine(); // 입력 버퍼에 남은 \n(개행 문자)을 미리 빼서 제거 -> 빈 장바구니를 만들어 줌
        System.out.println("num = " + num);

        System.out.print("문자열(문장) 입력 : ");
        String str = sc.nextLine();
        System.out.println("str = " + str);

        /* 2. nextLine()을 제외한 next~~() 메서드는
        *     공백문자(스페이스 바)를 토큰을 구분하는 기준으로 삼기 때문에
        *     입력되는 값에 공백문자가 포함되면 버퍼에 값이 남아있기 때문에
        *     오류가 발생될 수 있다.
        * */
    }
}
