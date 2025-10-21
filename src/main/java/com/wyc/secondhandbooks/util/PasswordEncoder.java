package com.wyc.secondhandbooks.util;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * @author 王亚川
 */
@Component
public class PasswordEncoder {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * 加密密码（注册时调用）
     * @param rawPassword 明文密码
     * @return 加密后的密码（BCrypt算法，每次加密结果不同）
     */
    public String encode(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    /**
     * 校验密码（登录时调用）
     * @param rawPassword 明文密码（用户输入）
     * @param encodedPassword 加密后的密码（数据库存储）
     * @return 是否匹配
     */
    public boolean matches(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}