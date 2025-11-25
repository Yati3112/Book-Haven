package com.example.BookHaven.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookHaven.entity.User;
import com.example.BookHaven.entity.Writer;
import com.example.BookHaven.service.WriterService;

@RestController
@RequestMapping("/writer")
public class WriterController {
	
	@Autowired
	WriterService writerService;
	
	@Autowired
	PasswordEncoder pwEncoder;
	
	@PostMapping("/writerRegister")
	public ResponseEntity<?> register(@Validated @RequestBody Writer writer) {
		Writer createdWriter = writerService.create(writer);
		if (createdWriter == null) {
			return ResponseEntity.badRequest()
					.body("User with same gmail already exists!");
		}
		return ResponseEntity.ok().body(createdWriter);
	}
	

}
