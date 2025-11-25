package com.example.BookHaven.Repo;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookHaven.entity.Book;
import com.example.BookHaven.entity.Category;

public interface BookRepo extends JpaRepository<Book, Integer> {
	
	public List<Book> findByCategory (Category category);
	
	public Book findByTitle(String title);
	
}
