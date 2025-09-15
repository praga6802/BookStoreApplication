package com.joni.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.joni.model.Book;
import com.joni.service.BookServiceImpl;

@RestController
public class BookController {

	@Autowired
	BookServiceImpl bookservice;
	
	
	@PostMapping("/addbook")
	public Book addBook(@RequestBody Book book) {
		return bookservice.addBook(book);
		
	}
	
	@GetMapping("/books")
	public List<Book> getAllBooks(){
		return bookservice.getAllBooks();
	}
	
	
	@GetMapping("/book/{id}")
	public Book getBookById(@PathVariable Long id) {
		return bookservice.getBookById(id);
	}
	
	
	@PutMapping("/updatebook/{id}")
	public Book updateBook(@PathVariable Long id,@RequestBody Book book) {
		return bookservice.updateBook(id, book);
	}
	
	@DeleteMapping("/deletebook/{id}")
	public String deleteBookById(@PathVariable Long id) {
		
		bookservice.deleteBook(id);
		return "Book with "+id+" has been deleted successfully";
		
		
	}
	
	
}
