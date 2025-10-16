package edu.icet.crm.controller;

import edu.icet.crm.dto.Customer;
import edu.icet.crm.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping("/customer")
public class CustomerController {

    final CustomerService service;

    @GetMapping("/get-all")     /* view Customer */
    public List<Customer> getCustomer(){
        return service.getCustomer();
    }

    @PostMapping("/add-customer")    /* Add Customer */
    @ResponseStatus(HttpStatus.CREATED)
    public void addCustomer(@RequestBody Customer customer){
        service.addCustomer(customer);
    }

    @GetMapping("/find-by-id/{id}")
    @ResponseStatus(HttpStatus.FOUND)
    public List<Customer> findById(@PathVariable Integer id){
        return service.findById(id);
    }

    @GetMapping("/find-by-firstName/{firstName}")
    @ResponseStatus(HttpStatus.FOUND)
    public List<Customer> findByFirstName(@PathVariable String firstName){
        return service.findByFirstName(firstName);
    }

    @GetMapping("/find-by-lastName/{lastName}")
    @ResponseStatus(HttpStatus.FOUND)
    public List<Customer> findByLastName(@PathVariable String lastName){
        return service.findByLastName(lastName);
    }

    @GetMapping("/find-by-contact/{contact}")
    @ResponseStatus(HttpStatus.FOUND)
    public List<Customer> findByContact(@PathVariable String contact){
        return service.findByContact(contact);
    }
}
