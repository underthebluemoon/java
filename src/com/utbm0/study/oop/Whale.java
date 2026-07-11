package com.utbm0.study.oop;

public class Whale {
    // class는 field와 method로 구성

    // field
    public String name = "고래";
    public static int age = 20;

    // method
    public void swimming() {
        System.out.println("고래가 헤엄칩니다.");
    }

    // static method
    public static void breath(String str) {
        System.out.println(str + "고래가 폐호흡 합니다.");
    }
}
