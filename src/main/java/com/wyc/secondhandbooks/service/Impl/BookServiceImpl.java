package com.wyc.secondhandbooks.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wyc.secondhandbooks.mapper.BookMapper;
import com.wyc.secondhandbooks.model.Book;
import com.wyc.secondhandbooks.service.BookService;
import org.springframework.stereotype.Service;

/**
 * @author 王亚川
 */
@Service
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService {
}
