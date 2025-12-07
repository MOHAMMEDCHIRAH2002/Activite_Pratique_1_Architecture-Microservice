package org.example.customerservice.repository;

import org.example.customerservice.entities.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface  CustomerRepository extends CrudRepository<Customer, Long> {
}
