package com.BookHaven.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.BookHaven.entity.User;

@Service
public interface UserService {
	
	public List<User> getAll();
	
	public User get(int id);
	
	public User create(User user);
	
	public User update(int id, User user);
	
	public boolean delete(int id);

}
