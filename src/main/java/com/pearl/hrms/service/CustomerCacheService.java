package com.pearl.hrms.service;
import com.pearl.hrms.entity.Customer;
import com.pearl.hrms.exception.CustomerNotFoundException;
import com.pearl.hrms.repository.CustomerRepo;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
@Service
public class CustomerCacheService {

    private final CustomerRepo customerRepo;

    public CustomerCacheService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Cacheable(value = "customers", key = "#customerId")
    public Customer getCustomerEntity(Integer customerId)
            throws CustomerNotFoundException {

        System.out.println("DB HIT : ID " + customerId);

        return customerRepo.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: " + customerId));
    }
}
