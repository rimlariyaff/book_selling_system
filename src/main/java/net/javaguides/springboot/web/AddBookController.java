package net.javaguides.springboot.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import net.javaguides.springboot.service.BookService;
import net.javaguides.springboot.service.UserService;
import net.javaguides.springboot.web.dto.UserRegistrationDto;
import net.javaguides.springboot.web.dto.addBook;

@Controller
@RequestMapping("/index")
public class AddBookController {

	private BookService bookService;

	public AddBookController(BookService bookService) {
		super();
		this.bookService = bookService;
	}
	
	@ModelAttribute("book")
    public addBook addbook() {
        return new addBook();
    } 
	
	@GetMapping
	public String showAddBookForm() {
		return "index";
	}
	
	@PostMapping
	public String registeredBook(@ModelAttribute("book") addBook addbook) {
		bookService.save(addbook);
		return "redirect:/index?success";
	}
}
