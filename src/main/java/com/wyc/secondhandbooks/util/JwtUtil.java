package com.wyc.secondhandbooks.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * @author 王亚川
 */

@Component
public class JwtUtil {
    // 密钥（建议放在配置文件中，此处简化）
    private static final String SECRET_KEY = "your-secret-key-123";
    // 过期时间（30分钟，单位：毫秒）
    private static final long EXPIRE_TIME = 30 * 60 * 1000;

    /**
     * 生成JWT令牌（静态方法，支持类名直接调用）
     * @param username 用户名（用于标识用户）
     * @param role 用户角色（附加信息，可选）
     * @return 生成的令牌字符串
     */
    public static String generateToken(String username, String role) {  // 声明为 static
        Date expireDate = new Date(System.currentTimeMillis() + EXPIRE_TIME);
        return JWT.create()
                .withSubject(username)  // 主题：存储用户名（唯一标识）
                .withClaim("role", role)  // 附加角色信息（自定义字段）
                .withExpiresAt(expireDate)  // 过期时间
                .sign(Algorithm.HMAC256(SECRET_KEY));  // 签名算法
    }

    // 其他方法（如验证令牌、解析信息）也建议声明为 static...
}
