package com.ohgiraffers.section04.wrapper;

public class Application2 {
    public static void main(String[] args) {
        /* Wrapper Class 종류 == 기본 자료형 종류 */

        /* parsing : 문자열(String)값을 다른 원하는 자료형/형태로 바꾸는 것 */

        /* 문자열 -> 기본자료형 parsing */
        byte b = Byte.parseByte("1");       // "1" -> (byte) 1
        short s = Short.parseShort("2");    // "2" -> (short) 2
        int i = Integer.parseInt("4");
        long l = Long.parseLong("8");			//8L은 안됨
        float f = Float.parseFloat("4.0");		//4.0f는 됨
        double d = Double.parseDouble("8.0");
        boolean bl = Boolean.parseBoolean("true");

        /* Character는 parsing 기능을 제공하지 않는다. */
        char c = "abc".charAt(0);


    }
}
