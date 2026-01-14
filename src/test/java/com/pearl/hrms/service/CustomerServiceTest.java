package com.pearl.hrms.service;

import com.pearl.hrms.dto.CustomerDTO;
import com.pearl.hrms.entity.Customer;
import com.pearl.hrms.exception.CustomerNotFoundException;
import com.pearl.hrms.repository.CustomerRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    private CustomerRepo customerRepo;

    @InjectMocks
    private CustomerServiceImpl customerService;

    // -----------------------------
    // Test Case 1: Add Customer
    // -----------------------------
    @Test
    void addCustomer_success() throws CustomerNotFoundException {

        CustomerDTO dto = new CustomerDTO();
        dto.setFirstName("Saloni");
        dto.setLastName("Sharma");
        dto.setEmail("saloni@gmail.com");
        dto.setDateOfBirth(LocalDate.of(2000, 5, 10));

        Customer savedCustomer = new Customer();
        savedCustomer.setCustomerId(1);
        savedCustomer.setFirstName("Saloni");
        savedCustomer.setLastName("Sharma");
        savedCustomer.setEmail("saloni@gmail.com");
        savedCustomer.setDateOfBirth(LocalDate.of(2000, 5, 10));

        when(customerRepo.save(any(Customer.class))).thenReturn(savedCustomer);

        Integer result = customerService.addCustomer(dto);

        assertEquals(1, result);
        verify(customerRepo, times(1)).save(any(Customer.class));
    }

    // -----------------------------
    // Test Case 2: Get Customer By ID
    // -----------------------------
    @Test
    void getCustomerById_success() throws CustomerNotFoundException {

        Customer customer = new Customer();
        customer.setCustomerId(1);
        customer.setFirstName("Saloni");

        when(customerRepo.findById(1)).thenReturn(Optional.of(customer));

        CustomerDTO result = customerService.getCustomerById(1);

        assertEquals("Saloni", result.getFirstName());
        verify(customerRepo).findById(1);
    }

    // -----------------------------
    // Test Case 3: Get All Customers
    // -----------------------------
    @Test
    void getAllCustomers_success() throws CustomerNotFoundException {

        Customer c1 = new Customer();
        c1.setCustomerId(1);
        c1.setFirstName("Saloni");

        Customer c2 = new Customer();
        c2.setCustomerId(2);
        c2.setFirstName("Amit");

        when(customerRepo.findAll()).thenReturn(List.of(c1, c2));

        List<CustomerDTO> result = customerService.getAllCustomers();

        assertEquals(2, result.size());
        verify(customerRepo).findAll();
    }

    // -----------------------------
    // Test Case 4: Update Customer
    // -----------------------------
    @Test
    void updateCustomer_success() throws CustomerNotFoundException {

        Integer customerId = 1;

        Customer existingCustomer = new Customer();
        existingCustomer.setCustomerId(customerId);
        existingCustomer.setFirstName("Old");
        existingCustomer.setLastName("Name");
        existingCustomer.setEmail("old@gmail.com");
        existingCustomer.setDateOfBirth(LocalDate.of(1999, 1, 1));

        CustomerDTO updateDTO = new CustomerDTO();
        updateDTO.setFirstName("New");
        updateDTO.setLastName("Name");
        updateDTO.setEmail("new@gmail.com");
        updateDTO.setDateOfBirth(LocalDate.of(2000, 2, 2));

        when(customerRepo.findById(customerId)).thenReturn(Optional.of(existingCustomer));
        when(customerRepo.save(any(Customer.class))).thenReturn(existingCustomer);

        CustomerDTO result = customerService.updateCustomer(customerId, updateDTO);

        assertEquals("New", result.getFirstName());
        assertEquals("new@gmail.com", result.getEmail());
    }

    // -----------------------------
    // Test Case 5: Delete Customer
    // -----------------------------
    @Test
    void deleteCustomer_success() throws CustomerNotFoundException {

        when(customerRepo.existsById(1)).thenReturn(true);

        customerService.deleteCustomerById(1);

        verify(customerRepo).deleteById(1);
    }

    // -----------------------------
    // Negative Test Case: Customer Not Found
    // -----------------------------
    @Test
    void getCustomerById_notFound() {

        when(customerRepo.findById(99)).thenReturn(Optional.empty());

        assertThrows(CustomerNotFoundException.class,
                () -> customerService.getCustomerById(99));
    }
}
