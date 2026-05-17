package com.project.service;

import java.util.List;
import java.util.Optional;

import com.project.dto.CustomerDTO;
import com.project.entity.CustomerEntity;

public interface CustomerService {

	CustomerEntity createCustomer(CustomerDTO customerDTO);
	
	List<CustomerEntity> getCustomers();
	
	CustomerEntity getCustomerById(Long id);
	
	CustomerEntity updateCustomer(Long id, CustomerDTO customerDTO);
	
	Boolean deleteCustomer(Long id);
} 
