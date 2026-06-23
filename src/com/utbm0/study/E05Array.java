package com.utbm0.study;

import java.util.Arrays;

public class E05Array {
    public static void main(String[] args) {

        // 길이 3의 int 배열 생성 및 초기화
        int[] arrInt = new int[5];
//        System.out.println(Arrays.toString(arrInt));
        arrInt[2] = 50;
//        System.out.println(Arrays.toString(arrInt));

        // 길이 4의 char 배열 생성 및 초기화 (요소의 값도 세팅)
        char[] arrChar = {'a', 'b', 'c', 'd'};
//        System.out.println(Arrays.toString(arrChar));

        // 배열의 복사 : 주소값 복사 -> 같은 객체 =
//        int[] originArr = {1, 2, 3};
//        System.out.println(Arrays.toString(originArr));
//        int[] copyArr = originArr;
//        System.out.println(Arrays.toString(copyArr));
//        System.out.println(originArr.equals(copyArr));
//        System.out.println(originArr == copyArr);
//
//        originArr[1] = 4;
//        System.out.println(Arrays.toString(copyArr));
//        System.out.println(originArr.equals(copyArr));
//        System.out.println(originArr == copyArr);
//
//        copyArr[1] = 555;
//        System.out.println(Arrays.toString(copyArr));
//        System.out.println(originArr.equals(copyArr));
//        System.out.println(originArr == copyArr);


        // for문을 이용한 복사 : 새로 생성 -> 다른 객체
//        int[] originArr = {1, 2, 3};
//        int[] copyArr = new int[originArr.length];
//        for(int i = 0; i < originArr.length; i++) {
//            copyArr[i] = originArr[i];
//        }
//        System.out.println(Arrays.toString(originArr));
//        System.out.println(Arrays.toString(copyArr));
//
//        copyArr[1] = 55;
//        System.out.println(Arrays.toString(originArr));
//        System.out.println(Arrays.toString(copyArr));


        // System.arraycopy() 이용해서 복사
//        int[] originArr = {1, 2, 3};
//        int[] copyArr = new int[originArr.length * 2];
//        System.arraycopy(originArr, 0, copyArr, 0, originArr.length);
//        System.out.println(Arrays.toString(originArr));
//        System.out.println(Arrays.toString(copyArr));
//
//        copyArr[1] = 55;
//        System.out.println(Arrays.toString(originArr));
//        System.out.println(Arrays.toString(copyArr));


        // Arrays.copyOf() 이용해서 복사
//        int[] originArr = {1, 2, 3};
//        int[] copyArr = new int[originArr.length * 2];
//        copyArr = Arrays.copyOf(originArr, originArr.length);
//        System.out.println(Arrays.toString(originArr));
//        System.out.println(Arrays.toString(copyArr));
//
//        copyArr[1] = 55;
//        System.out.println(Arrays.toString(originArr));
//        System.out.println(Arrays.toString(copyArr));


        // 다차원 배열
        int[][] arrMD = {
                {1, 2, 3}
                , {4, 5, 6}
                , {7, 8, 9}
        };
        System.out.println(arrMD[1][2]);


        // 배열의 API
        int[] arrInt1 = {1, 2, 3};
        int[] arrInt2 = {1, 2, 3};

        // 배열의 길이 반환
        System.out.println(arrInt1.length);

        // 배열이 같은지 비교
        System.out.println(Arrays.equals(arrInt1, arrInt2));

        // 다차원 배열 비교
        int[][] arrIntDM1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] arrIntDM2 = {{1, 2, 3}, {4, 5, 6}};
        System.out.println(Arrays.deepEquals(arrIntDM1, arrIntDM2));

        // 배열의 정렬
        int[] arrSort = {5, 2, 76, 89, 1, 2};
        Arrays.sort(arrSort);
        System.out.println(Arrays.toString(arrSort));

    }
}
