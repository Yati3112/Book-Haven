package com.example.BookHaven.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.BookHaven.Repo.WriterRepo;
import com.example.BookHaven.entity.Writer;
@Service
public class WriterServiceImpl implements WriterService {
	
	@Autowired
	WriterRepo writerRepo;

	@Autowired
	PasswordEncoder pwEncoder;
	
	@Override
	public List<Writer> getAll() {
		// TODO Auto-generated method stub
		return writerRepo.findAll();
	}

	@Override
	public Writer get(int id) {
		// TODO Auto-generated method stub
		return writerRepo.findById(id).orElse(null);
	}

	@Override
	public Writer create(Writer writer) {
		// TODO Auto-generated method stub
		Writer tempGmailhecWriter=writerRepo.findByGmail(writer.getGmail());
		if(tempGmailhecWriter!= null) {
		return null;}
		
		writer.setPwd(pwEncoder.encode(writer.getPwd()));
		writer.setCreateDate(LocalDateTime.now());
		return writerRepo.save(writer);
		
	}

	@Override
	public Writer update(int id, Writer writer) {
		// TODO Auto-generated method stub
		
		Writer toUpdateWriter=this.get(id);
		if(toUpdateWriter==null) {
		return null;}
		toUpdateWriter.setName(writer.getName());
		toUpdateWriter.setCreatedAt(LocalDateTime.now());
		toUpdateWriter.setPwd(writer.getPwd());
		return writerRepo.save(toUpdateWriter);
	}

	@Override
	public boolean delete(int id) {
		// TODO Auto-generated method stub
		return false;
	}

}
