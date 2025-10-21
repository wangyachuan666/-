package com.wyc.secondhandbooks.util;

import java.util.Random;

/**
 * 随机字符串工具类
 * @author 王亚川
 */
public class RandomStringUtils {
    // 字符池：包含大小写字母和数字（可根据需求增减，如去掉大写字母）
    private static final String CHAR_POOL = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final Random RANDOM = new Random();

    /**
     * 生成指定长度的随机字符串
     * @param length 字符串长度（如 8-12）
     * @return 随机字符串
     */
    public static String generateRandomString(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("长度必须大于 0");
        }
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            // 从字符池随机取一个字符
            int index = RANDOM.nextInt(CHAR_POOL.length());
            sb.append(CHAR_POOL.charAt(index));
        }
        return sb.toString();
    }
}
