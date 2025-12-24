package com.example.Library.Management.System.repo;

import com.example.Library.Management.System.entity.Books;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BooksRepo extends JpaRepository<Books,Integer> {

}
