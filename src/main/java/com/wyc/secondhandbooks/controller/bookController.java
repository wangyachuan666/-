package com.wyc.secondhandbooks.controller;

import com.wyc.secondhandbooks.model.DTO.BookDTO;
import com.wyc.secondhandbooks.service.BookService;
import com.wyc.secondhandbooks.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 王亚川
 */
@RestController
@CrossOrigin
public class bookController {

    @Autowired
    BookService bookService;

//    @PostMapping("/addbook")
//    public Result addbook(BookDTO bookDTO){
//
//
//    }

}
