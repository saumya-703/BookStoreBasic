package com.codewithsam.store.Service;

import com.codewithsam.store.DTO.BookDTO;
import org.springframework.stereotype.Service;

import java.awt.print.Book;

@Service
public class BookService {
    public BookDTO getBookData(int id){
        BookDTO dto= new BookDTO();
        dto.setBookName("Atomic Habits");
        dto.setAuthorName("Jhon wrestling");
        return dto;
    }
}
