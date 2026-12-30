package com.ohgiraffers.section02.protect;

import com.ohgiraffers.section02.finalkeyword.SuperClass;

public class child2 {

    public void method() {
        SuperClass s = new SuperClass();
        // s.test1(); // private는 같은 클래스 내에서만
        // s.test2(); // (default)는 같은 패키지 내에서만

        // Child2 클래스는 SuperClass를 상속받지 않아
        // protected 접근 불가
        // s.test3(); // protected
        s.test4(); // public
    }
}
