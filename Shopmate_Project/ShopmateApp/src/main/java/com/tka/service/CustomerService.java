
package com.tka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.model.Customer;
import com.tka.repo.CustomerRepo;

@Service
public class CustomerService {

    @Autowired
    CustomerRepo customerRepo;

    // Verify Login Credentials
    public Customer verifyLoginCred(String username, String password) {

        return customerRepo.findByUsernameAndPassword(username, password);
    }

    // Add Customer
    public Customer addCustomer(Customer customer) {

        return customerRepo.save(customer);
    }

    // Get Customer By ID
    public Customer getCustomerById(int cid) {

        return customerRepo.findById(cid).orElse(null);
    }

}
