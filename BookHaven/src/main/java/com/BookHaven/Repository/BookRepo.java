package com.BookHaven.Repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.BookHaven.entity.Book;
import com.BookHaven.entity.Category;

public interface BookRepo extends JpaRepository<Book, Integer> {
	
	public List<Book> fingByCategory (Category category);
	
	public Book fingByTitle(String title);
	
}
