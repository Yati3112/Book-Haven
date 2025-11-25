package com.example.BookHaven.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.BookHaven.entity.Writer;
@Service
public interface WriterService {
	
	public List<Writer> getAll();
	
	public Writer get(int id);
	
	public Writer create(Writer writer);
	
	public Writer update(int id, Writer writer);
	
	public boolean delete(int id);
	
	

}
