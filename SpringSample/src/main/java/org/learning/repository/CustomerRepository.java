package org.learning.repository;

import org.learning.model.Customer;

import java.util.List;

public interface CustomerRepository {
    List<Customer> findAll();
}
