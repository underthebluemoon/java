package com.utbm0.study;

public class E02Operator {
    public static void main(String[] args) {

        // 산술 연산자
        int num1 = 5;
        int num2 = 4;
//        System.out.printf("num1: " + "%d" + " | " + "num2: " + "%d%n", num1, num2 );

        int sum = num1 + num2;
//        System.out.println(sum);

        int minus = num1 - num2;
//        System.out.println(minus);

        int multiply = num1 * num2;
//        System.out.println(multiply);

        int divide = num1 / num2;
//        System.out.println(divide); // 몫: 정수끼리 -> 소수점 버림

        int mod = num1 % num2;
//        System.out.println(mod); // 나머지


        // 산술 대입 연산자
        num1 += 1;
//        System.out.printf("+= : " + "%d%n", num1);

        num1 -= 1;
//        System.out.printf("-= : " + "%d%n", num1);

        num1 *= 5;
//        System.out.printf("*= : " + "%d%n", num1);

        num1 /= 5;
//        System.out.printf("/= : " + "%d%n", num1);

        num1 %= 2;
//        System.out.printf("%%= : " + "%d%n", num1);


        // 증감 연산자
        num1 ++;
//        System.out.printf("++ : " + "%d%n", num1);

        ++num1;
//        System.out.printf("++ : " + "%d%n", num1);

        num1 = 0;
//        System.out.println(num1++);
//        System.out.println(num1);


        // 비교 연산자
        num1 = 1;
        num2 = 2;
//        System.out.printf("num1: " + "%d" + " | " + "num2: " + "%d%n", num1, num2 );

        System.out.println(num1 > num2);
        System.out.println(num1 < num2);
        System.out.println(num1 >= num2);
        System.out.println(num1 <= num2);
        System.out.println(num1 == num2);
        System.out.println(num1 != num2);


        // 문자열의 비교
        String str = "자바";
        System.out.println(str.equals("자바"));


        // 논리 연산자
        System.out.println(num1 == num2 && num1 > 3);
        System.out.println(num1 == num2 || num1 > 3);
        System.out.println(num1 == num2);
        System.out.println(!(num1 == num2));


        // 삼항 연산자
        String result = num1 > num2 ? "num1이 큼" : "num1이 작음";
        System.out.println(result);


    }
}
