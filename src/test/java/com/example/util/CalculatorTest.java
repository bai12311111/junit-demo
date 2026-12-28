package com.example.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Calculator 单元测试类。
 */
@DisplayName("计算器 Calculator 测试")
class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("加法：两数相加")
    void testAdd() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(-1, calculator.add(2, -3));
    }

    @Test
    @DisplayName("减法：两数相减")
    void testSubtract() {
        assertEquals(1, calculator.subtract(5, 4));
    }

    @Test
    @DisplayName("乘法：两数相乘")
    void testMultiply() {
        assertEquals(12, calculator.multiply(3, 4));
        assertEquals(0, calculator.multiply(7, 0));
    }

    @Test
    @DisplayName("除法：正常整除")
    void testDivide() {
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test
    @DisplayName("除法：除数为 0 应抛出异常")
    void testDivideByZero() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(6, 0));
        assertEquals("除数不能为 0", ex.getMessage());
    }

    @ParameterizedTest(name = "{0} 是偶数 -> {1}")
    @DisplayName("参数化：判断偶数")
    @CsvSource({"4, true", "7, false", "0, true", "-2, true"})
    void testIsEven(int number, boolean expected) {
        assertEquals(expected, calculator.isEven(number));
    }
}
