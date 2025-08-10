package com.user.application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.application.entity.Reader;
import com.user.application.service.ReaderService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/v1")
public class ReaderController {
	
	@Autowired
	ReaderService readerService;
	
	
	@GetMapping("/get/{id}")
	public Reader getReaderById(@PathVariable("id") Long id) {
		return readerService.getReaderById(id);
		
	}
	
	@PostMapping("/add")
	public Reader addReader(@RequestBody Reader reader) {
		return readerService.addReader(reader);
	}
	
	@PutMapping("/update")
	public Reader updateReader(@RequestBody Reader reader) {
		return readerService.updateReader(reader);
	}
	
	@GetMapping("/getAll")
	public List<Reader> getAllReaders() {
		return readerService.getAllReaders();
	}
	
	
	@DeleteMapping("/delete/{id}")
	public String deleteReaderById(@PathVariable("id") Long id) {
		return readerService.deleteReader(id);
	}

	
	

}
