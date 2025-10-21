package com.wyc.secondhandbooks.model.DTO;



import lombok.Data;

@Data
public class LoginResponseDTO {
    private String token;         // JWT令牌
    private String username;      // 用户名
    private String role;          // 角色
}
