package com.wyc.secondhandbooks.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wyc.secondhandbooks.model.Book;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BookMapper extends BaseMapper<Book> {
}
