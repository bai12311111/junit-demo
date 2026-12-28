package com.example.util;

/**
 * 课堂演示用的简单计算器，供 JUnit 单元测试调用。
 */
public class Calculator {

    /** 加法 */
    public int add(int a, int b) {
        return a + b;
    }

    /** 减法 */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** 乘法 */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * 除法。
     * @param divisor 除数，不能为 0
     * @throws IllegalArgumentException 当除数为 0 时抛出
     */
    public int divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("除数不能为 0");
        }
        return dividend / divisor;
    }

    /** 判断是否为偶数 */
    public boolean isEven(int number) {
        return number % 2 == 0;
    }
}
