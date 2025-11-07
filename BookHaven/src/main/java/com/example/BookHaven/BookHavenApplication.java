package com.example.BookHaven;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.BookHaven.entity.Category;
import com.BookHaven.entity.User;
import com.BookHaven.service.CategoryService;
import com.BookHaven.service.UserService;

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
		
		/*userService.create(
				new User(
				1,"Admin","1234","admin@gmail.com"
				)
				);*/
		
		categoryService.create(new Category("Romance"));
		categoryService.create(new Category("Fantasy"));
		categoryService.create(new Category("Science Fiction"));
		categoryService.create(new Category("Drama"));
		categoryService.create(new Category(" Historical Fiction"));
		categoryService.create(new  Category( " Religion"));
	
	
	
}
}



