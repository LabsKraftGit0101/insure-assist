package com.insureassist.insure_assist.service;

import com.insureassist.insure_assist.model.Customer;
import com.insureassist.insure_assist.repository.CustomerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class CustomerService {

    private CustomerRepository customerRepository;
    private PasswordEncoder passwordEncoder;

    // Save a new customer (for registration)
    public Customer registerCustomer(Customer customer) {
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));  // Hash the password
        return customerRepository.save(customer);
    }

    // Find a customer by email
    public Customer findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    // Check if the customer exists (for login)
    public boolean isCustomerExist(String email) {
        return customerRepository.findByEmail(email) != null;
    }
}
