package com.app.hotelmanagerproyect.services;

import com.app.hotelmanagerproyect.dtos.CustomerDTO;
import com.app.hotelmanagerproyect.entities.Customer;

import java.util.List;

public interface CustomerService {
    CustomerDTO createCustomer(CustomerDTO customerDTO);
    CustomerDTO updateCustomer(Long customerID,CustomerDTO customerDTO);
    String deleteCustomer(Long customerID);
    CustomerDTO getCustomer(Long customerID);
    List<CustomerDTO> getCustomers();
}
