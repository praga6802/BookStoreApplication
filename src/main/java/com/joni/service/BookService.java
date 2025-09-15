package com.joni.service;

import com.joni.model.Book;

import java.util.List;
public interface BookService {
	
	
	Book addBook(Book book);
	List<Book> getAllBooks();
	Book getBookById(Long id);
	Book updateBook(Long id, Book updateBook);
	void deleteBook(Long id);

}
