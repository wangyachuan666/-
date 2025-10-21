package com.wyc.secondhandbooks.model;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 书籍审核日志表实体类
 */
@Data
@TableName("book_audit_log")
public class BookAuditLog {
    @TableId(type = IdType.AUTO)
    private Long logId; // 日志ID（主键）

    private Long bookId; // 书籍ID（关联book表）

    private Long userId; // 审核人ID（关联user表，通常为管理员）

    private Integer action; // 审核操作（0：驳回，1：通过）

    private String reason; // 审核原因/备注

    private LocalDateTime operateTime; // 操作时间
}
