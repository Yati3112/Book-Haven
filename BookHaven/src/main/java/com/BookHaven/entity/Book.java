package com.BookHaven.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	private String title;
	
	private String writer;
	
	private String language;
	
	private String bookpath;
	
	private String coverpath;
	
	@ManyToOne
	@JoinColumn(name= "category_id", referencedColumnName = "id", nullable = false)
	private Category category;
	
	
	private LocalDateTime updatedAt;
	
	private LocalDateTime createdAt;
		
	}
	
	

