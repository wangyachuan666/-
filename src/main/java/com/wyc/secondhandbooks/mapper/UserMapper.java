package com.wyc.secondhandbooks.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wyc.secondhandbooks.model.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author 王亚川
 */

@Mapper
public interface UserMapper extends BaseMapper<User> {

    void adduser(User user);
}
