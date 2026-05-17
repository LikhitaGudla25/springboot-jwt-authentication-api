package com.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.CustomerDTO;
import com.project.entity.CustomerEntity;
import com.project.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
public class CustomerController {

	private final CustomerService service;

	public CustomerController(CustomerService service) {
		
		this.service = service;
	}

	
	@PostMapping
	public ResponseEntity<CustomerEntity> createCustomer(@Valid @RequestBody CustomerDTO customerDTO) {
		//return service.createCustomer(customerDTO);
		return new ResponseEntity<>(service.createCustomer(customerDTO),HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<CustomerEntity>> getCustomers() {
		return new ResponseEntity<>(service.getCustomers(),HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CustomerEntity> getCustomerById(@PathVariable Long id) {
		return new ResponseEntity<>(service.getCustomerById(id),HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CustomerEntity> updateCustomer(@PathVariable Long id,@Valid @RequestBody CustomerDTO customerDTO) {
		return new ResponseEntity<>(service.updateCustomer(id, customerDTO),HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Boolean> deleteCustomerById(@PathVariable Long id) {
		return new ResponseEntity<>(service.deleteCustomer(id),HttpStatus.OK);
	}
}
