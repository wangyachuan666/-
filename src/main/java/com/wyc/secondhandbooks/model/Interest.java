package com.wyc.secondhandbooks.model;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户兴趣/收藏表实体类
 */
@Data
@TableName("interest")
public class Interest {
    @TableId(type = IdType.AUTO)
    private Long interestId; // 兴趣记录ID（主键）

    private Long bookId; // 书籍ID（关联book表）

    private Long userId; // 用户ID（关联user表）

    private LocalDateTime createTime;
}
