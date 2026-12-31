package com.ohgiraffers.section04.wrapper;

public class Application1 {
    public static void main(String[] args) {
        /* Wrapper Class 사용법 이해하기 */
        int num = 128;

        // 기본 자료형 변수는 객체가 아니다. (.연산자로 참조할 것이 없음)
        // System.out.println(num.?);

        /* Boxing : int -> Integer */

        // Integer iNum0 = new Integer(num);
        // Integer(int)'은(는) 버전 9 이상에서 지원 중단되며 제거될 예정입니다
        
        Integer iNum = Integer.valueOf(num);
        System.out.println(iNum.intValue()); // 저장된 값을 int로 반환
        
        /* Auto Boxing(컴파일러) */
        Integer iNum2 = 300; // -> Integer.valueOf(300)
        System.out.println("iNum2 = " + iNum2);
        
        /* Unboxing : Integer -> int */
        int num3 = iNum2.intValue();
        
        /* Auto Unboxing */
        int num4 = iNum2; // == iNum2.intValue()
        System.out.println("num4 = " + num4);

        // int == Integer -> int == int (자동 변환)
        System.out.println(num == iNum);
    }
}
