package com.pearl.hrms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pearl.hrms.dto.CustomerDTO;
import com.pearl.hrms.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.env.Environment;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    @MockBean
    private Environment env;

    @Autowired
    private ObjectMapper objectMapper;

    // --------------------------------
    // TEST CASE 1: Add Customer (Positive)
    // --------------------------------
    @Test
    void addCustomer_success() throws Exception {

        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setFirstName("Saloni");
        customerDTO.setLastName("Sharma");
        customerDTO.setEmail("saloni@gmail.com");
        customerDTO.setDateOfBirth(LocalDate.of(2000, 5, 10));

        Mockito.when(customerService.addCustomer(Mockito.any(CustomerDTO.class)))
                .thenReturn(101);

        Mockito.when(env.getProperty("customer.add.success"))
                .thenReturn("Customer added successfully");

        mockMvc.perform(post("/api/customers/addcustomer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customerDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Customer added successfully"))
                .andExpect(jsonPath("$.customerId").value(101));
    }

    // --------------------------------
    // TEST CASE 2: Get All Customers
    // --------------------------------
    @Test
    void getAllCustomers_success() throws Exception {

        CustomerDTO c1 = new CustomerDTO();
        c1.setCustomerId(1);
        c1.setFirstName("Saloni");
        c1.setLastName("Sharma");
        c1.setEmail("saloni@gmail.com");
        c1.setDateOfBirth(LocalDate.of(2000, 5, 10));

        CustomerDTO c2 = new CustomerDTO();
        c2.setCustomerId(2);
        c2.setFirstName("Amit");
        c2.setLastName("Kumar");
        c2.setEmail("amit@gmail.com");
        c2.setDateOfBirth(LocalDate.of(1998, 3, 15));

        Mockito.when(customerService.getAllCustomers())
                .thenReturn(List.of(c1, c2));

        Mockito.when(env.getProperty("customer.getall.success"))
                .thenReturn("Customers fetched successfully");

        mockMvc.perform(get("/api/customers/getallcustomer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Customers fetched successfully"))
                .andExpect(jsonPath("$.customers").isArray())
                .andExpect(jsonPath("$.customers.length()").value(2))
                .andExpect(jsonPath("$.customers[0].firstName").value("Saloni"));
    }
}
