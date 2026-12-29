package ch06;

import java.sql.SQLOutput;

public class OperatorPriorityTest {
    public static void main(String[] args){
        // 1. 산술 연산자 우선 순위: 곱셈이 덧셈보다 우선함
        int result1 = 5 + 3 * 2;
        System.out.println("result1 = " + result1);

        // 괄호를 사용하면 우선순위를 1순위로 높일 수 있음
        int result2 = (5 + 3) * 2; // 8 * 2 = 16
        System.out.println("result2 = " + result2);

        // 2. 비고 연산자와 논리 연산자의 우선 순위: 비교 연산자가 우선함
        boolean result3 = (10 > 5) && (3 < 1); //true && false -> false
        System.out.println("result3 = " + result3);
    }
}
