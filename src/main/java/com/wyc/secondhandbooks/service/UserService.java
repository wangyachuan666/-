package com.wyc.secondhandbooks.service;

import com.wyc.secondhandbooks.model.DTO.LoginDTO;
import com.wyc.secondhandbooks.model.DTO.LoginResponseDTO;
import com.wyc.secondhandbooks.model.DTO.RegisterDTO;

/**
 * @author 王亚川
 */

public interface UserService {
    // 注册
    Object register(RegisterDTO registerDTO);

    // 登录
    LoginResponseDTO login(LoginDTO loginDTO);
}