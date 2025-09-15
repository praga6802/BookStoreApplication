package com.joni.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.joni.model.Book;
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
	
	

}
