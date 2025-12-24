package com.example.Library.Management.System.controller;

import com.example.Library.Management.System.entity.Books;
import com.example.Library.Management.System.entity.Category;
import com.example.Library.Management.System.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;


    @GetMapping
    public ResponseEntity<List<Category>> getAllCategorys(){
        List<Category> categories = categoryService.getAllCategory();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getBooks(@PathVariable int id){
        Category category = categoryService.getCategouryById(id);
        if(category == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    @PostMapping("")
    public ResponseEntity<Category> saveBooks(@RequestBody Category category){
        Category createCategory = categoryService.saveOrUpdate(category);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(createCategory);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateAuthor (@PathVariable int id , @RequestBody Category category){
        Category existingCategory = categoryService.getCategouryById(id);
        if(existingCategory == null){
            return ResponseEntity.notFound().build();
        }
        category.setId(id);
        categoryService.saveOrUpdate(category);
        return ResponseEntity.ok(category);
    }



    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> removeAuthor (@PathVariable int id){
        Category category = categoryService.getCategouryById(id);
        if(category == null){
            return ResponseEntity.notFound().build();
        }
        categoryService.deleteCategoryById(id);
        return ResponseEntity.noContent().build();
    }


}
