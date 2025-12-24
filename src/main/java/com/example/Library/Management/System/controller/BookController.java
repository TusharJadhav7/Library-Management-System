package com.example.Library.Management.System.controller;

import com.example.Library.Management.System.entity.Author;
import com.example.Library.Management.System.entity.Books;
import com.example.Library.Management.System.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<Books>> getAllBooks(){
        List<Books> books = bookService.getAllbooks();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Books> getBooks(@PathVariable int id){
        Books books = bookService.getBookById(id);
        if(books == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(books);
    }

    @PostMapping
    public ResponseEntity<Books> saveBooks(@RequestBody Books books){
        Books createbook = bookService.saveOrUpdate(books);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(createbook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Books> updateAuthor (@PathVariable int id , @RequestBody Books books){
        Books existingBook = bookService.getBookById(id);
        if(existingBook == null){
            return ResponseEntity.notFound().build();
        }
        books.setId(id);
        bookService.saveOrUpdate(books);
        return ResponseEntity.ok(books);
    }



    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> removeAuthor (@PathVariable int id){
        Books books = bookService.getBookById(id);
        if(books == null){
            return ResponseEntity.notFound().build();
        }
        bookService.deleteBookById(id);
        return ResponseEntity.noContent().build();
    }

}
