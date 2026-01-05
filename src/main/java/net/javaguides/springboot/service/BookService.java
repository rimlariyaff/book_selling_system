package net.javaguides.springboot.service;

import org.springframework.security.core.bookdetails.BookDetailsService;

import net.javaguides.springboot.model.Book;

import net.javaguides.springboot.web.dto.addBook;

public interface BookService extends BookDetailsService{
	Book save(addBook addbook);
}
