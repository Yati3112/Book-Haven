package com.example.BookHaven.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookHaven.service.BookService;
import com.example.BookHaven.service.CategoryService;
import com.example.BookHaven.service.UserService;
import com.example.BookHaven.service.WriterService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	BookService bookmovie;
	
	@Autowired
	WriterService writerService;
	
	@Autowired
	UserService userService;
	
	@Autowired
	CategoryService categoryService;

}
