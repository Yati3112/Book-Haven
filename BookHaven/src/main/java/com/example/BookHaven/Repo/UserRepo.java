package com.example.BookHaven.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookHaven.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {
	
	User findByGmail(String gmail);
	
	User findByName(String name);

}
