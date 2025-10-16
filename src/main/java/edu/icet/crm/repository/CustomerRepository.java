package edu.icet.crm.repository;

import edu.icet.crm.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<CustomerEntity,Integer> {

    List<CustomerEntity> findByFirstName(String firstName);
    List<CustomerEntity> findByContact(String contact);
   List<CustomerEntity> findByLastName(String lastName);

}
