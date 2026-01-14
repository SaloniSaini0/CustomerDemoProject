package com.pearl.hrms.controller;

import com.pearl.hrms.dto.CustomerDTO;
import com.pearl.hrms.exception.CustomerNotFoundException;
import com.pearl.hrms.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final Environment env; // Spring Environment to read properties

    public CustomerController(CustomerService customerService, Environment env) {
        this.customerService = customerService;
        this.env = env;
    }

    // ----------------------------
    // Add a new customer
    // ----------------------------
    @PostMapping("/addcustomer")
    public ResponseEntity<Map<String, Object>> addCustomer( @Valid  @RequestBody CustomerDTO customerDTO)
            throws CustomerNotFoundException {

        Integer customerId = customerService.addCustomer(customerDTO);

        Map<String, Object> response = new HashMap<>();
        response.put("message", env.getProperty("customer.add.success"));
        response.put("customerId", customerId);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ----------------------------
    // Update an existing customer
    // ----------------------------
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCustomer(
            @PathVariable("id") Integer customerId, @Valid
            @RequestBody CustomerDTO customerDTO) throws CustomerNotFoundException {

        CustomerDTO updatedCustomer = customerService.updateCustomer(customerId, customerDTO);

        Map<String, Object> response = new HashMap<>();
        response.put("message", env.getProperty("customer.update.success"));
        response.put("customer", updatedCustomer);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // ----------------------------
    // Get all customers
    // ----------------------------
    @GetMapping("/getallcustomer")
    public ResponseEntity<Map<String, Object>> getAllCustomers() throws CustomerNotFoundException {
        List<CustomerDTO> customers = customerService.getAllCustomers();

        Map<String, Object> response = new HashMap<>();
        response.put("message", env.getProperty("customer.getall.success"));
        response.put("customers", customers);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // ----------------------------
    // Get customer by ID
    // ----------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getCustomerById(@PathVariable("id") Integer customerId)
            throws CustomerNotFoundException {

        CustomerDTO customerDTO = customerService.getCustomerById(customerId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", env.getProperty("customer.getbyid.success"));
        response.put("customer", customerDTO);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // ----------------------------
    // Delete customer by ID
    // ----------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteCustomer(@PathVariable("id") Integer customerId)
            throws CustomerNotFoundException {

        customerService.deleteCustomerById(customerId);

        Map<String, String> response = new HashMap<>();
        response.put("message", env.getProperty("customer.delete.success"));

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
