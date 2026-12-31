package com.w2182029.support_desk.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.w2182029.support_desk.model.Customer;
import org.springframework.stereotype.Repository;

/**
 * Keeps customers in memory, so the data is lost when the application stops.
 */
@Repository
public class InMemoryCustomerRepository implements CustomerRepository {

	private final Map<Long, Customer> customers = new HashMap<>();
	private long nextId = 1;

	public InMemoryCustomerRepository() {
		save(new Customer(null, "Nimal Perera", "nimal@example.com"));
		save(new Customer(null, "Sara Khan", "sara@example.com"));
		save(new Customer(null, "James Wilson", "james@example.com"));
		save(new Customer(null, "Amaya Silva", "amaya@example.com"));
		save(new Customer(null, "Chen Wei", "chen@example.com"));
	}

	@Override
	public List<Customer> findAll() {
		return new ArrayList<>(customers.values());
	}

	@Override
	public Optional<Customer> findById(Long id) {
		return Optional.ofNullable(customers.get(id));
	}

	@Override
	public Customer save(Customer customer) {
		if (customer.getId() == null) {
			customer.setId(nextId);
			nextId++;
		}
		customers.put(customer.getId(), customer);
		return customer;
	}

	@Override
	public void deleteById(Long id) {
		customers.remove(id);
	}

}
