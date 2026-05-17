package com.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.dto.CustomerDTO;
import com.project.entity.CustomerEntity;
import com.project.exception.CustomerNotFoundException;
import com.project.exception.EmailAlreadyExistsException;
import com.project.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	private final CustomerRepository repo;

	public CustomerServiceImpl(CustomerRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public CustomerEntity createCustomer(CustomerDTO customerDTO) {
		if(repo.findByCustomerEmail(customerDTO.getCustomerEmail()).isPresent()) {
			throw new EmailAlreadyExistsException("Email already exists");
		}
		CustomerEntity customer=new CustomerEntity();
		customer.setCustomerName(customerDTO.getCustomerName());
		customer.setCustomerEmail(customerDTO.getCustomerEmail());
		customer.setCustomerPhone(customerDTO.getCustomerPhone());
		customer.setCustomerAddress(customerDTO.getCustomerAddress());
		
		return repo.save(customer);
	}

	@Override
	public List<CustomerEntity> getCustomers() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public CustomerEntity getCustomerById(Long id) {
		return repo.findById(id).orElseThrow(()-> new CustomerNotFoundException(
                "Customer  with  ID   "  +  id  + "  not found"));
	}

	@Override
	public CustomerEntity updateCustomer(Long id, CustomerDTO customerDTO) {
		Optional <CustomerEntity> existingCustomer= repo.findById(id);
		CustomerEntity updatedCustomer= existingCustomer.get();
		updatedCustomer.setCustomerName(customerDTO.getCustomerName());
		updatedCustomer.setCustomerEmail(customerDTO.getCustomerEmail());
		updatedCustomer.setCustomerPhone(customerDTO.getCustomerPhone());
		updatedCustomer.setCustomerAddress(customerDTO.getCustomerAddress());
		return repo.save(updatedCustomer);
	}

	@Override
	public Boolean deleteCustomer(Long id) {
		repo.findById(id).orElseThrow(()-> new CustomerNotFoundException(
                "Customer  with  ID   "  +  id  + "  not found to delete"));
		repo.deleteById(id);
		return true;
		
	}	
	
}
