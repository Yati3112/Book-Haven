package com.example.BookHaven.controller;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.BookHaven.service.BookService;
import com.example.BookHaven.service.CategoryService;

public class BookController {
	
	@Autowired
	BookService bookService;
	
	@Autowired
	CategoryService categoryService;
	
	

}
