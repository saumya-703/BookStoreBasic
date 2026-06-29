package com.codewithsam.store.controller;

import com.codewithsam.store.DTO.BookDTO;
import com.codewithsam.store.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class BookStoreController {
    @Autowired
    BookService service;

    @GetMapping("/{id}")
    public BookDTO getBooksdata(@PathVariable int id){
        return service.getBookData(id);
    }
}
