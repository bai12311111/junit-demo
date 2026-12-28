package com.example.util;

/**
 * 字符串工具类，供 JUnit 单元测试调用。
 */
public class StringUtils {

    /** 反转字符串，null 入参返回 null */
    public static String reverse(String input) {
        if (input == null) {
            return null;
        }
        return new StringBuilder(input).reverse().toString();
    }

    /** 判断是否为空（null 或长度为 0） */
    public static boolean isEmpty(String input) {
        return input == null || input.isEmpty();
    }

    /** 统计字母个数 */
    public static int countLetters(String input) {
        if (input == null) {
            return 0;
        }
        int count = 0;
        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                count++;
            }
        }
        return count;
    }
}
