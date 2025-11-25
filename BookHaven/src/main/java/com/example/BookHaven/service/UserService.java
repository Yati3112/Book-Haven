package com.example.BookHaven.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.BookHaven.entity.User;
import com.example.BookHaven.entity.Writer;

@Service
public interface UserService {
	
	public List<User> getAll();
	
	public User get(int id);
	
	public User create(User user);
	
	public User update(int id, User user);
	
	public boolean delete(int id);

}
