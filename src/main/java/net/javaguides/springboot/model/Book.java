package net.javaguides.springboot.model;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;


@Entity
@Table(name = "book")

public class Book {
	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "book_name")
	private String book_name;
	
	@Column(name = "ISBN_No")
	private String ISBN_No;
	
	@Column(name = "missing_pages")
	private String missing_pages;
	
	@Column(name = "price")
	private String price;
	
	@Column(name = "condition")
	private String condition;
	
	
	public Book(){
		 
	}
	
	public Book(String book_name, String ISBN_No, String missing_pages, String price,String condition) {
		super();
		this.book_name = book_name;
		this.ISBN_No = ISBN_No;
		this.missing_pages = missing_pages;
		this.price = price;
		this.condition = condition;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getName() {
		return book_name;
	}
	public void setName(String book_name) {
		this.book_name = book_name;
	}
	public String getIsbn() {
		return ISBN_No;
	}
	public void setIsbn(String ISBN_No) {
		this.ISBN_No = ISBN_No;
	}
	public String getMissingPages() {
		return missing_pages;
	}
	public void setMissingPages(String missing_pages) {
		this.missing_pages = missing_pages;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
}
