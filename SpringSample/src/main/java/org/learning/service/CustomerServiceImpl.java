package org.learning.service;

import org.learning.model.Customer;
import org.learning.repository.CustomerRepository;
import org.learning.repository.HibernateCustomerRepositoryImpl;

import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository = new HibernateCustomerRepositoryImpl();

    //Setter Injection


    public List<Customer> findAll(){
        return customerRepository.findAll();
    }



}
