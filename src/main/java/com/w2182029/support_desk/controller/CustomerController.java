package com.w2182029.support_desk.controller;

import java.util.List;

import com.w2182029.support_desk.model.Customer;
import com.w2182029.support_desk.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class CustomerController {

	private final CustomerService customerService;

	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}

	@Operation(summary = "List all customers")
	@GetMapping
	public List<Customer> findAll() {
		return customerService.findAll();
	}

	@Operation(summary = "Get one customer by ID")
	@GetMapping("/{id}")
	public Customer findById(@PathVariable Long id) {
		return customerService.findById(id);
	}

	@Operation(summary = "Create a customer")
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Customer create(@RequestBody Customer customer) {
		return customerService.create(customer);
	}

	@Operation(summary = "Update a customer's name and email")
	@PutMapping("/{id}")
	public Customer update(@PathVariable Long id, @RequestBody Customer customer) {
		return customerService.update(id, customer);
	}

	@Operation(summary = "Delete a customer")
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		customerService.delete(id);
	}

}
