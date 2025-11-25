package com.example.BookHaven.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookHaven.Repo.BookRepo;
import com.example.BookHaven.entity.Book;
import com.example.BookHaven.entity.Category;

@Service
public class BookServiceImpl implements BookService {
		@Autowired
		BookRepo bookrepo;
		
		
	@Override
	public List<Book> getAll() {
		// TODO Auto-generated method stub
		return bookrepo.findAll();
	}

	@Override
	public Book get(int id) {
		// TODO Auto-generated method stub
		return bookrepo.findById(id).orElse(null);
	}

	@Override
	public Book create(Book book) {
		// TODO Auto-generated method stub
		book.setCreatedAt(LocalDateTime.now());;
		return bookrepo.save(book);
	}

	@Override
	public Book update(int id, Book book) {
		// TODO Auto-generated method stub
		Book toUpdateBook= this.get(id);
		if (toUpdateBook== null) {
		return null;
		}
		toUpdateBook.setTitle(book.getTitle());
		toUpdateBook.setCategory(book.getCategory());
		toUpdateBook.setBookpath(book.getBookpath());
		toUpdateBook.setCoverpath(book.getCoverpath());
		toUpdateBook.setWriter(book.getWriter());
		toUpdateBook.setUpdatedAt(LocalDateTime.now());
		bookrepo.save(toUpdateBook);
		return toUpdateBook;
	}

	@Override
	public boolean delete(int id) {
		// TODO Auto-generated method stub
		Book book=this.get(id);
		if(book == null) {
			return false;
		}
		bookrepo.deleteById(id);
		return true;
	}

	@Override
	public List<Book> getAllByCategory(Category category) {
		// TODO Auto-generated method stub
		return bookrepo.findByCategory(category);
	}

	@Override
	public Book getByTitle(String title) {
		// TODO Auto-generated method stub
		return bookrepo.findByTitle(title);
	}

}
