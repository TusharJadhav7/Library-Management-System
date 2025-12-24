package com.example.Library.Management.System.service;


import com.example.Library.Management.System.entity.Author;
import com.example.Library.Management.System.entity.Category;
import com.example.Library.Management.System.repo.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepo categoryRepo;

    public List<Category> getAllCategory(){
        return categoryRepo.findAll();
    }

    public Category getCategouryById(int id){
        return categoryRepo.findById(id).orElseThrow(()-> new RuntimeException("Given id is incorrect"));
    }

    public Category saveOrUpdate(Category category){
        return categoryRepo.save(category);
    }
    public void deleteCategoryById(int id){
        categoryRepo.findById(id).orElseThrow(()-> new RuntimeException("Given id is incorrect"));

        categoryRepo.deleteById(id);

    }

}
