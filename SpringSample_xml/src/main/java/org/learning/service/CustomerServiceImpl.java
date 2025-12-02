package org.learning.service;

import org.learning.model.Customer;
import org.learning.repository.CustomerRepository;

import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;

    //Setter Injection
    public CustomerServiceImpl(){

    }

    //Constructor Injection
    public CustomerServiceImpl(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public List<Customer> findAll(){
        return customerRepository.findAll();
    }



}
