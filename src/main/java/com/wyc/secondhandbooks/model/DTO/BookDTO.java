package com.wyc.secondhandbooks.model.DTO;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 王亚川
 */
@Data
public class BookDTO {


        private String title; // 书名

        private String author; // 作者

        private String isbn; // ISBN编号（唯一）

        private String publisher; // 出版社

        private BigDecimal originalPrice; // 原价

        private BigDecimal salePrice; // 售价

        private String conditionDesc; // 书籍品相描述

        private String contact; // 联系方式


        private String imagePaths; // 图片路径


        private String courseName; // 关联课程名称

}
