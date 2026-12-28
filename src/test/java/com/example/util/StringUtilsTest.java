package com.example.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * StringUtils 单元测试类。
 */
@DisplayName("字符串工具 StringUtils 测试")
class StringUtilsTest {

    @Test
    @DisplayName("反转字符串")
    void testReverse() {
        assertEquals("cba", StringUtils.reverse("abc"));
        assertNull(StringUtils.reverse(null));
    }

    @Test
    @DisplayName("判断空串")
    void testIsEmpty() {
        assertTrue(StringUtils.isEmpty(null));
        assertTrue(StringUtils.isEmpty(""));
        assertFalse(StringUtils.isEmpty("hello"));
    }

    @Test
    @DisplayName("统计字母个数")
    void testCountLetters() {
        assertEquals(5, StringUtils.countLetters("Hello123"));
        assertEquals(0, StringUtils.countLetters(null));
        assertEquals(0, StringUtils.countLetters("123!@#"));
    }
}
