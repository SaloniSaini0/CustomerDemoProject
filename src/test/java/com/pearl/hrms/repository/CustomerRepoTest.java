package com.pearl.hrms.repository;

import com.pearl.hrms.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CustomerRepoTest {

    @Autowired
    private CustomerRepo customerRepo;

    // -----------------------------
    // TEST CASE 1: Save Customer
    // -----------------------------
    @Test
    void saveCustomer_success() {

        Customer customer = new Customer();
        customer.setFirstName("Saloni");
        customer.setLastName("Sharma");
        customer.setEmail("saloni@gmail.com");
        customer.setDateOfBirth(LocalDate.of(2000, 5, 10));

        Customer savedCustomer = customerRepo.save(customer);

        assertNotNull(savedCustomer.getCustomerId());
        assertEquals("Saloni", savedCustomer.getFirstName());
    }

    // -----------------------------
    // TEST CASE 2: Find By ID
    // -----------------------------
    @Test
    void findCustomerById_success() {

        Customer customer = new Customer();
        customer.setFirstName("Amit");
        customer.setLastName("Kumar");
        customer.setEmail("amit@gmail.com");
        customer.setDateOfBirth(LocalDate.of(1998, 3, 15));

        Customer saved = customerRepo.save(customer);

        Optional<Customer> found = customerRepo.findById(saved.getCustomerId());

        assertTrue(found.isPresent());
        assertEquals("Amit", found.get().getFirstName());
    }

    // -----------------------------
    // TEST CASE 3: Find All Customers
    // -----------------------------
    @Test
    void findAllCustomers_success() {

        Customer c1 = new Customer();
        c1.setFirstName("Saloni");
        c1.setLastName("Sharma");
        c1.setEmail("saloni@gmail.com");
        c1.setDateOfBirth(LocalDate.of(2000, 5, 10));

        Customer c2 = new Customer();
        c2.setFirstName("Amit");
        c2.setLastName("Kumar");
        c2.setEmail("amit@gmail.com");
        c2.setDateOfBirth(LocalDate.of(1998, 3, 15));

        customerRepo.save(c1);
        customerRepo.save(c2);

        List<Customer> customers = customerRepo.findAll();

        assertEquals(2, customers.size());
    }

    // -----------------------------
    // TEST CASE 4: Delete Customer
    // -----------------------------
    @Test
    void deleteCustomer_success() {

        Customer customer = new Customer();
        customer.setFirstName("Delete");
        customer.setLastName("Test");
        customer.setEmail("delete@gmail.com");
        customer.setDateOfBirth(LocalDate.of(1995, 1, 1));

        Customer saved = customerRepo.save(customer);

        customerRepo.deleteById(saved.getCustomerId());

        Optional<Customer> deleted = customerRepo.findById(saved.getCustomerId());

        assertFalse(deleted.isPresent());
    }
}
