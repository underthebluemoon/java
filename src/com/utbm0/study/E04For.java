package com.utbm0.study;

public class E04For {
    public static void main(String[] args) {

        // 구구단 2~9단 출력

        for(int i = 2; i < 10; i++) {
            for(int i2 = 1; i2 < 10; i2++) {
                System.out.printf("%d * %d = ", i, i2);
                System.out.println(i * i2);
            }
        }

    }
}
