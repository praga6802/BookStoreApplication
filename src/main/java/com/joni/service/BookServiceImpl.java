package com.joni.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.joni.model.Book;
import com.joni.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	BookRepository repo;

	@Override
	public Book addBook(Book book) {
		return repo.save(book);
	}

	@Override
	public List<Book> getAllBooks() {

		return repo.findAll();
	}

	@Override
	public Book getBookById(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("Book with id " + id + " not found"));
	}

	@Override
	public Book updateBook(Long id, Book updateBook) {

		Book existBook = repo.findById(id).orElseThrow(() -> new RuntimeException("Book with id " + id + " not found"));
		if (updateBook.getAuthor() != null && !updateBook.getAuthor().isEmpty())
			existBook.setAuthor(updateBook.getAuthor());
		if (updateBook.getPrice() != 0.0)
			existBook.setPrice(updateBook.getPrice());
		if (updateBook.getStock() != 0)
			existBook.setStock(updateBook.getStock());

		return repo.save(existBook);
	}

	@Override
	public void deleteBook(Long id) {

		//
		if (!repo.existsById(id)) {
			throw new RuntimeException("Book with id: " + id + " not found");
		}
		repo.deleteById(id);
	}

}
