package com.wyc.secondhandbooks.model;



import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 书籍信息表实体类
 */
@Data
@TableName("book")
public class Book {
    @TableId(type = IdType.AUTO)
    private Long bookId; // 书籍ID（主键）

    private Long sellerId; // 卖家ID

    private String title; // 书名

    private String author; // 作者

    private String isbn; // ISBN编号（唯一）

    private String publisher; // 出版社

    private BigDecimal originalPrice; // 原价

    private BigDecimal salePrice; // 售价

    private String conditionDesc; // 书籍品相描述

    private String contact; // 联系方式

    private Integer status; // 书籍状态（0：待售，1：已售，2：下架）

    private String imagePaths; // 图片路径

    private LocalDateTime createTime; // 创建时间

    private LocalDateTime updatedTime; // 更新时间

    private String courseName; // 关联课程名称
}
