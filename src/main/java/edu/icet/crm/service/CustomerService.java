package edu.icet.crm.service;

import edu.icet.crm.dto.Customer;

import java.util.List;

public interface CustomerService {

    List<Customer> getCustomer();
    void addCustomer(Customer customer);

    List<Customer> findByFirstName(String firstName);

    List<Customer> findByContact(String contact);

    List<Customer> findByLastName(String lastName);

    List<Customer> findById(Integer id);
}
