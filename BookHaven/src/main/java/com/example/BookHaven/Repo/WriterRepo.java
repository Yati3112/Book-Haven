package com.example.BookHaven.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookHaven.entity.Writer;

public interface WriterRepo extends JpaRepository<Writer, Integer> {
	
	
 Writer findByGmail(String gmail);
 
 Writer findByName(String name);
 
 
}
