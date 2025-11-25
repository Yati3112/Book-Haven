package com.example.BookHaven.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookHaven.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer>{

}
