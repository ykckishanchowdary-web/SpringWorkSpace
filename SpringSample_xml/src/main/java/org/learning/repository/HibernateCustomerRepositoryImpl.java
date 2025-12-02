package org.learning.repository;

import org.learning.model.Customer;

import java.util.ArrayList;
import java.util.List;

public class HibernateCustomerRepositoryImpl implements CustomerRepository {

    @Override
    public List<Customer> findAll(){

        List<Customer> customers = new ArrayList<>();

        Customer customer = new Customer();

        customer.setFirstName("kishan");
        customer.setLastName("yarlagadda");

        customers.add(customer);

        return customers;
    }
}
