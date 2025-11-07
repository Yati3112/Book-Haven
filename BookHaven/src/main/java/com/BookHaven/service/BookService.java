package com.BookHaven.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.BookHaven.entity.Book;
import com.BookHaven.entity.Category;

@Service
public interface BookService {
	
	public List<Book> getAll();
	
	public Book get(int id);
	
	public Book create(Book book);
	
	public Book update(int id,Book book);
	
	public boolean delete(int id);
	
	public List<Book> getAllByCategory(Category category);
	
	public Book getByTitle(String title);
	
	

}
