
package com.pearl.hrms.service;
import com.pearl.hrms.dto.CustomerDTO;
import com.pearl.hrms.entity.Customer;
import com.pearl.hrms.event.CustomerCreatedEvent;
import com.pearl.hrms.exception.CustomerNotFoundException;
import com.pearl.hrms.repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private ApplicationEventPublisher eventPublisher;

    private final CustomerRepo customerRepo;
    private final CustomerCacheService customerCacheService;

    public CustomerServiceImpl(CustomerRepo customerRepo,
                               CustomerCacheService customerCacheService) {
        this.customerRepo = customerRepo;
        this.customerCacheService = customerCacheService;
    }

    // ======================
    // ADD CUSTOMER
    // ======================
    @Override
    @CacheEvict(value = "customers", allEntries = true)
    public Integer addCustomer(CustomerDTO customerDTO) {

        Customer customer = dtoToEntity(customerDTO);
        Customer savedCustomer = customerRepo.save(customer);

        // 🔥 ASYNC EVENT FIRE
        eventPublisher.publishEvent(
                new CustomerCreatedEvent(
                        savedCustomer.getCustomerId(),
                        savedCustomer.getEmail()
                )
        );

        return savedCustomer.getCustomerId();
    }


    // ======================
    // UPDATE CUSTOMER
    // ======================
    @Override
    @CacheEvict(value = "customers", key = "#customerId")
    public CustomerDTO updateCustomer(Integer customerId, CustomerDTO customerDTO)
            throws CustomerNotFoundException {

        Customer customer =
                customerCacheService.getCustomerEntity(customerId);

        customer.setFirstName(customerDTO.getFirstName());
        customer.setLastName(customerDTO.getLastName());
        customer.setEmail(customerDTO.getEmail());
        customer.setDateOfBirth(customerDTO.getDateOfBirth());

        Customer updatedCustomer = customerRepo.save(customer);
        return entityToDto(updatedCustomer);
    }

    // ======================
    // GET ALL (NO CACHE FOR NOW)
    // ======================
    @Override
    public List<CustomerDTO> getAllCustomers()
            throws CustomerNotFoundException {

        List<Customer> customers = customerRepo.findAll();

        if (customers.isEmpty()) {
            throw new CustomerNotFoundException("No customers found");
        }

        return customers.stream()
                .map(this::entityToDto)
                .collect(Collectors.toList());
    }

    // ======================
    // GET BY ID (CACHE WORKING)
    // ======================
    @Override
    public CustomerDTO getCustomerById(Integer customerId)
            throws CustomerNotFoundException {

        Customer customer =
                customerCacheService.getCustomerEntity(customerId);

        return entityToDto(customer);
    }

    // ======================
    // DELETE
    // ======================
    @Override
    @CacheEvict(value = "customers", key = "#customerId")
    public void deleteCustomerById(Integer customerId)
            throws CustomerNotFoundException {

        if (!customerRepo.existsById(customerId)) {
            throw new CustomerNotFoundException("Customer not found with id: " + customerId);
        }

        customerRepo.deleteById(customerId);
    }

    // ======================
    // DTO ↔ ENTITY
    // ======================
    private Customer dtoToEntity(CustomerDTO customerDTO) {
        Customer customer = new Customer();
        customer.setFirstName(customerDTO.getFirstName());
        customer.setLastName(customerDTO.getLastName());
        customer.setEmail(customerDTO.getEmail());
        customer.setDateOfBirth(customerDTO.getDateOfBirth());
        return customer;
    }

    private CustomerDTO entityToDto(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setCustomerId(customer.getCustomerId());
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setEmail(customer.getEmail());
        dto.setDateOfBirth(customer.getDateOfBirth());
        return dto;
    }
}
