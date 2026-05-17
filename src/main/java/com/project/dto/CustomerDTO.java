package com.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerDTO {

	@NotBlank(message="Customer name should not be blank")
	private String customerName;
	
	@NotBlank(message="Email cannot be blank")
	@Email(message="Invalid email format")
	private String customerEmail;
	
	@NotBlank(message="Phone number cannot be blank")
	@Size(min=10, max=10, message="Number must contain exactly 10 numbers")
	private String customerPhone;
	
	@NotBlank(message="Address cannot be blank")
	private String customerAddress;

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}
	
	
	
	
	
	
}
