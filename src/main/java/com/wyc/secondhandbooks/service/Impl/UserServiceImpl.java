package com.wyc.secondhandbooks.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wyc.secondhandbooks.exception.ServiceException;
import com.wyc.secondhandbooks.mapper.UserMapper;
import com.wyc.secondhandbooks.model.DTO.LoginDTO;
import com.wyc.secondhandbooks.model.DTO.LoginResponseDTO;
import com.wyc.secondhandbooks.model.DTO.RegisterDTO;
import com.wyc.secondhandbooks.model.User;
import com.wyc.secondhandbooks.service.UserService;
import com.wyc.secondhandbooks.util.JwtUtil;
import com.wyc.secondhandbooks.util.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @author 王亚川
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserMapper userMapper;


    @Override
    public Object register(RegisterDTO registerDTO) {
        // 检查用户名是否已存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", registerDTO.getUsername());
        User existingUser = userMapper.selectOne(queryWrapper);
        if (existingUser != null) {
            throw new SecurityException("用户名已存在");
        }

        String randomNickname = RandomStringUtils.generateRandomString(10);

        //创建用户对象并设置属性
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(registerDTO.getPassword());
        user.setCreateTime(LocalDateTime.now());
        user.setStatus(1);
        user.setRole(1);
        user.setNickname(randomNickname);

        //保存到数据库
        userMapper.adduser(user);
        return user;
    }

    @Override
    public LoginResponseDTO login(LoginDTO loginDTO) {
        // 1. 查询用户是否存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", loginDTO.getUsername());
        User user = userMapper.selectOne(queryWrapper);
        if (user == null) {
            throw new ServiceException("用户名或密码错误");
        }

        // 2. 检查用户状态（是否禁用）
        if (user.getStatus() == 0) {
            throw new ServiceException("账号已禁用，请联系管理员");
        }

        // 3. 明文密码验证（仅调试用！生产环境严禁使用！）
        boolean passwordMatch = loginDTO.getPassword().equals(user.getPassword());
        if (!passwordMatch) {
            throw new ServiceException("用户名或密码错误");
        }

        // 4. 生成JWT令牌
        String token = JwtUtil.generateToken(user.getUsername(), String.valueOf(user.getRole()));

        // 5. 构造响应
        LoginResponseDTO responseDTO = new LoginResponseDTO();
        responseDTO.setToken(token);
        responseDTO.setUsername(user.getUsername());
        responseDTO.setRole(String.valueOf(user.getRole()));
        return responseDTO;
    }
}