package com.w2182029.support_desk.service;

import java.util.List;

import com.w2182029.support_desk.exception.BadRequestException;
import com.w2182029.support_desk.exception.NotFoundException;
import com.w2182029.support_desk.model.Customer;
import com.w2182029.support_desk.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

	private final CustomerRepository customerRepository;

	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	public List<Customer> findAll() {
		return customerRepository.findAll();
	}

	public Customer findById(Long id) {
		return customerRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Customer " + id + " not found"));
	}

	public Customer create(Customer customer) {
		validate(customer);
		customer.setId(null);
		return customerRepository.save(customer);
	}

	public Customer update(Long id, Customer changes) {
		Customer customer = findById(id);
		validate(changes);
		customer.setName(changes.getName());
		customer.setEmail(changes.getEmail());
		return customerRepository.save(customer);
	}

	public void delete(Long id) {
		findById(id);
		customerRepository.deleteById(id);
	}

	private void validate(Customer customer) {
		if (customer.getName() == null || customer.getName().isBlank()) {
			throw new BadRequestException("Customer name must not be empty");
		}
		if (customer.getEmail() == null || !customer.getEmail().contains("@")) {
			throw new BadRequestException("Customer email must be a valid email address");
		}
	}

}
