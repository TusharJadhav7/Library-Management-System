package com.example.Library.Management.System.service;

import com.example.Library.Management.System.entity.Author;
import com.example.Library.Management.System.entity.Books;
import com.example.Library.Management.System.repo.BooksRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    BooksRepo booksRepo;

    public List<Books> getAllbooks(){
        return booksRepo.findAll();
    }

    public Books getBookById(int id){
        return booksRepo.findById(id).orElseThrow(()-> new RuntimeException("Given id is incorrect"));
    }

    public Books saveOrUpdate(Books books){
        return booksRepo.save(books);
    }
    public void deleteBookById(int id){
        booksRepo.findById(id).orElseThrow(()-> new RuntimeException("Given id is incorrect"));

        booksRepo.deleteById(id);

    }
}
