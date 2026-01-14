package com.pearl.hrms.service;

import com.pearl.hrms.dto.CustomerDTO;
import com.pearl.hrms.exception.CustomerNotFoundException;

import java.util.List;

public interface CustomerService {
    public  Integer addCustomer(CustomerDTO customerDTO) throws CustomerNotFoundException;
  public   CustomerDTO updateCustomer(Integer customerId, CustomerDTO customerDTO)  throws CustomerNotFoundException;
  public   List<CustomerDTO> getAllCustomers() throws  CustomerNotFoundException;
   public CustomerDTO getCustomerById(Integer customerId)  throws CustomerNotFoundException;
 public    void deleteCustomerById(Integer customerId)  throws CustomerNotFoundException;

}

