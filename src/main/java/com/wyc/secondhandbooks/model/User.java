package com.wyc.secondhandbooks.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户信息表实体类
 * @author 王亚川
 */
@Data
@TableName("user") // 对应数据库表名
public class User {
    @TableId(type = IdType.AUTO) // 自增主键
    private Long userId; // 用户ID（主键）

    private String username; // 用户名

    private String password; // 密码

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间

    private Integer role; // 用户角色（0：普通用户，1：管理员等）

    private Integer status; // 账号状态（0：禁用，1：正常）

    private String phone; // 手机号

    private String nickname; // 昵称

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedTime; // 更新时间
}