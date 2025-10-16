package edu.icet.crm.service.impl;

import edu.icet.crm.dto.Customer;
import edu.icet.crm.entity.CustomerEntity;
import edu.icet.crm.repository.CustomerRepository;
import edu.icet.crm.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    final CustomerRepository repository;
    final ModelMapper mapper;

    @Override
    public List<Customer> getCustomer() {
        List<Customer> customers = new ArrayList<>();
        repository.findAll().forEach(customer->
            customers.add(mapper.map(customer, Customer.class)));
            return customers;
    }

    @Override
    public void addCustomer(Customer customer) {
        repository.save(mapper.map(customer, CustomerEntity.class));
    }

    @Override
    public List<Customer> findByFirstName(String firstName) {
        List<Customer> customers = new ArrayList<>();
        repository.findByFirstName(firstName).forEach(entity->{
            customers.add(mapper.map(entity,Customer.class));
        });
        return customers;
    }

    @Override
    public List<Customer> findByContact(String contact) {
        List<Customer> customers = new ArrayList<>();
        repository.findByContact(contact).forEach(entity->{
            customers.add(mapper.map(entity,Customer.class));
        });
        return customers;
    }

    @Override
    public List<Customer> findByLastName(String lastName) {
        List<Customer> customers = new ArrayList<>();
        repository.findByLastName(lastName).forEach(entity->{
            customers.add(mapper.map(entity,Customer.class));
        });
        return customers;
    }

    @Override
    public List<Customer> findById(Integer id) {
        List<Customer> customers = new ArrayList<>();
        repository.findById(id).ifPresent(entity->{
            customers.add(mapper.map(entity, Customer.class));
        });
        return customers;
    }

}
