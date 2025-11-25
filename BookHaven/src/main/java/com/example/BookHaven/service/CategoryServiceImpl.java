package com.example.BookHaven.service;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookHaven.Repo.CategoryRepo;
import com.example.BookHaven.entity.Category;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	@Autowired
	CategoryRepo categoryrepo;
	
	
	@Override
	public List<Category> getAll() {
		// TODO Auto-generated method stub
		return categoryrepo.findAll();
	}

	@Override
	public Category get(int id) {
		// TODO Auto-generated method stub
		return categoryrepo.findById(id).orElse(null);
	}

	@Override
	public Category create(Category category) {
		// TODO Auto-generated method stub
		return categoryrepo.save(category);
	}

	@Override
	public Category update(int id, Category category) {
		// TODO Auto-generated method stub
		Category toUpdateCategory=this.get(id);
		if(toUpdateCategory==null) {
		return null;
		}
		toUpdateCategory.setId(id);
		toUpdateCategory.setType(category.getType());;
		return categoryrepo.save(category);
		
	}

	@Override
	public boolean delete(int id) {
		// TODO Auto-generated method stub
		Category category =this.get(id);
		if(category == null) {
		return false;
		}
		categoryrepo.deleteById(id);
		return true;
	}

}
