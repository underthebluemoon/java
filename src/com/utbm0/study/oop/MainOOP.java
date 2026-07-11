package com.utbm0.study.oop;

public class MainOOP {
    public static void main(String[] args) {
        // Whale 클래스를 인스턴스 생성
        Whale whale = new Whale();

        System.out.println(whale.name);
        whale.swimming();

        // static 멤버들에게 접근 -> class 자체의 것
        System.out.println(whale.age);
        whale.breath("테스트");

        // 접근 제어 지시자 확인용
        AccessModifier accessModifier = new AccessModifier();
        System.out.println(accessModifier.numPublic);       // 공개
        System.out.println(accessModifier.numProtected);    // 같은 패키지 & 자식
//        System.out.println(accessModifier.numPrivate);    // 클래스 내부만 -> 접근 불가
        System.out.println(accessModifier.numDefault);      // 같은 패키지 소속

        // 오버로딩 테스트
        Overloading overloading = new Overloading();
        overloading.print();
        overloading.print('t');
        overloading.print(1, 2);
    }
}
