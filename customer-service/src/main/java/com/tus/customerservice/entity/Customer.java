package com.tus.customerservice.entity;
import java.time.LocalDate;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // table will be created automatically and customer is parent table
public class Customer {
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
	private Long id; 
	private String name; 
	private String email; 
	private LocalDate createdAt;
	
	//constructor	
	public Customer(Long id, String name, String email, LocalDate createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.createdAt = createdAt;
	}
	
	public Customer() {
	}

	//getters and setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

}
