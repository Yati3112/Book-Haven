package com.BookHaven.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString


public class User {
	
	@Id	
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	private LocalDateTime createDate;
	
	private String name;
	
	private String gmail;
	
	private String pwd;
	
	private  UserRole role;
	
	private List<Book> booklist;
	
	private LocalDateTime lastJoinDate;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
	
	
}
