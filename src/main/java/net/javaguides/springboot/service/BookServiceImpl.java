package net.javaguides.springboot.service;

import java.util.Arrays;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import net.javaguides.springboot.model.Book;
import net.javaguides.springboot.model.Role;
import net.javaguides.springboot.model.User;
import net.javaguides.springboot.repository.BookRepository;
import net.javaguides.springboot.repository.UserRepository;
import net.javaguides.springboot.web.dto.addBook;

@Service
public class BookServiceImpl implements BookService {
	
	private BookRepository bookRepository;
	
	public BookServiceImpl(BookRepository bookRepository) {
		super();
		this.bookRepository = bookRepository;
	}
	
	public Book save(addBook addbook) {
		Book book = new Book(addbook.getName(), 
				addbook.getIsbn(), addbook.getMissingPages(),
				addbook.getPrice(), addbook.getCondition());
		
		return bookRepository.save(book);
	}

	
}
