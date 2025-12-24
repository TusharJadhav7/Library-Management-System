package com.example.Library.Management.System.controller;

import com.example.Library.Management.System.entity.Author;
import com.example.Library.Management.System.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping
    public ResponseEntity<List<Author>> getAllAuthors(){
        List<Author> authors = authorService.getAllAuthor();
        return ResponseEntity.ok(authors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author> getAuthor(@PathVariable int id){
        Author author = authorService.getAuthorById(id);
        if(author == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(author);
    }

    @PostMapping("")
    public ResponseEntity<Author> saveAuthor(@RequestBody Author author){
        Author createAuthor = authorService.saveOrUpdate(author);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(createAuthor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Author> updateAuthor (@PathVariable int id , @RequestBody Author author){
        Author existingAuthor = authorService.getAuthorById(id);
        if(existingAuthor == null){
            return ResponseEntity.notFound().build();
        }
        author.setId(id);
        authorService.saveOrUpdate(author);
        return ResponseEntity.ok(author);
    }



    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> removeAuthor (@PathVariable int id){
        Author author = authorService.getAuthorById(id);
        if(author == null){
            return ResponseEntity.notFound().build();
        }
        authorService.deleteAuthorById(id);
        return ResponseEntity.noContent().build();
    }






}
