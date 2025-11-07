package com.BookHaven.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.BookHaven.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {
	
	User findByGmail(String gmail);
	
	User fibdByName(String name);

}
