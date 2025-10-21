package com.wyc.secondhandbooks.model;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户操作日志表实体类
 */
@Data
@TableName("user_operate_log")
public class UserOperateLog {
    @TableId(type = IdType.AUTO)
    private Long logId; // 日志ID（主键）

    private Long userId; // 操作用户ID

    private Integer actionId; // 操作类型ID（1：浏览，2：收藏，3：购买等）

    private Long bookId; // 关联书籍ID

    private LocalDateTime operateTime; // 操作时间
}