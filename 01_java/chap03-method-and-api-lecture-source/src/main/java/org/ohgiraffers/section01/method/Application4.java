package org.ohgiraffers.section01.method;

public class Application4 {
    public static void main(String[] args) {

        Application4 application4 = new Application4();

        // 메서드 호출 후 종료될 때
        // return에 작성된 값이 호출구문이 작성된 곳으로 돌아옴
        int result = application4.testMethod(); // 1234
        System.out.println("result = " + result);

        /* 메서드 호출 시 값 전달하고 리턴값 돌려 받기 */
        System.out.println( application4.twoNumberSum(10.2, 4.6) );
    }


    public int testMethod(){
        // return 들고 돌아갈 값;
        return 1234;
    }

    /**
     * 전달 받은 두 실수를 더해서 반환하는 메서드
     * @param num1
     * @param num2
     * @return num1 + num2
     */
    public double twoNumberSum(double num1, double num2){
        return num1 + num2;
    }



}
