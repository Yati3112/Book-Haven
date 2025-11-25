package com.BookHaven.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.BookHaven.Repository.UserRepo;
import com.BookHaven.entity.User;
import com.BookHaven.entity.UserRole;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	UserRepo userRepo;
	
	@Autowired
	PasswordEncoder pwEncoder;

	@Override
	public List<User> getAll() {
		// TODO Auto-generated method stub
		return userRepo.findAll();
	}

	@Override
	public User get(int id) {
		// TODO Auto-generated method stub
		return userRepo.findById(id).orElse(null);
	}

	@Override
	public User create(User user) {
		// TODO Auto-generated method stub
		User tempGmailheckUser= userRepo.findByGmail(user.getGmail());
		if(tempGmailheckUser != null) {
		return null;
		}
		user.setRole(UserRole.user);
		user.setPwd(pwEncoder.encode(user.getPwd()));
		user.setCreateDate(LocalDateTime.now());
		user.setCreateDate(LocalDateTime.now());
		return userRepo.save(user);
		
		
	}

	@Override
	public User update(int id, User user) {
		// TODO Auto-generated method stub
		User toUpdateUser =this.get(id);
		if(toUpdateUser==null) {
		return null;
		}
		toUpdateUser.setName(user.getName());
		toUpdateUser.setUpdatedAt(LocalDateTime.now());
		toUpdateUser.setPwd(user.getPwd());
		toUpdateUser.setRole(user.getRole());
		return userRepo.save(toUpdateUser);
	}

	@Override
	public boolean delete(int id) {
		// TODO Auto-generated method stub
		return false;
	}

}
