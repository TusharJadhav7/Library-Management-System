package com.example.Library.Management.System.service;

import com.example.Library.Management.System.entity.Author;
import com.example.Library.Management.System.repo.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepo authorRepo;

    public List<Author>getAllAuthor(){
        return authorRepo.findAll();
    }

    public Author getAuthorById(int id){
        return authorRepo.findById(id).orElseThrow(()-> new RuntimeException("Given id is incorrect"));
    }

    public Author saveOrUpdate(Author author){
        return authorRepo.save(author);
    }
    public void deleteAuthorById(int id){
         authorRepo.findById(id).orElseThrow(()-> new RuntimeException("Given id is incorrect"));

         authorRepo.deleteById(id);

    }



}
