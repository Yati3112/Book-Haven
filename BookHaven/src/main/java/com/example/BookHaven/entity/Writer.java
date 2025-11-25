package com.example.BookHaven.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Writer {
	
	
	@Id	
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	private LocalDateTime createDate;
	
	private String name;
	
	private String author_name;
	
	private String gmail;
	
	private String recovery_gmail;
	
	private String pwd;
	
	private String gender;

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "book_id")
	private List<Book> booklist=new ArrayList<>();
	
	private LocalDateTime lastJoinDate;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;

	

}
