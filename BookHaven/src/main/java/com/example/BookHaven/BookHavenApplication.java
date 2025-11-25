package com.example.BookHaven;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.BookHaven.entity.Category;
import com.example.BookHaven.entity.User;
import com.example.BookHaven.service.CategoryService;
import com.example.BookHaven.service.UserService;

@SpringBootApplication
public class BookHavenApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(BookHavenApplication.class, args);
	}
	
//@Autowired	
//UserService userService;
	
@Autowired
CategoryService categoryService;


@Override
public void run(String... args) throws Exception 
	// TODO Auto-generated method stub
	
	
	 {
		
	
		
		categoryService.create(new Category("Romance"));
		categoryService.create(new Category("Fantasy"));
		categoryService.create(new Category("Science Fiction"));
		categoryService.create(new Category("Drama"));
		categoryService.create(new Category(" Historical Fiction"));
		categoryService.create(new  Category( " Religion"));
	
	
	
}
}



