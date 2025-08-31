package com.app.hotelmanagerproyect.servicesimpl;

import com.app.hotelmanagerproyect.dtos.CustomerDTO;
import com.app.hotelmanagerproyect.entities.Customer;
import com.app.hotelmanagerproyect.exceptions.ResourceNotFoundException;
import com.app.hotelmanagerproyect.mapperdtos.CustomerMapper;
import com.app.hotelmanagerproyect.repositories.CustomerRepository;
import com.app.hotelmanagerproyect.services.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    private Customer findEmployeeOrThrow(Long customerID) {
        return customerRepository.findById(customerID)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee with iD: " + customerID + " not found"));
    }

    @Override
    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        Customer customer = CustomerMapper.mapCustomerDTOToCustomer(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return CustomerMapper.mapCustomerToCustomerDTO(savedCustomer);
    }

    @Override
    public CustomerDTO updateCustomer(Long customerID, CustomerDTO customerDTO) {
        Customer customer = findEmployeeOrThrow(customerID);
        customer.setFirstName(customerDTO.getFirstName());
        customer.setLastName(customerDTO.getLastName());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhoneNumber(customerDTO.getPhoneNumber());
        Customer updatedCustomer = customerRepository.save(customer);
        return CustomerMapper.mapCustomerToCustomerDTO(updatedCustomer);
    }

    @Override
    public String deleteCustomer(Long customerID) {
        Customer customer = findEmployeeOrThrow(customerID);
        customerRepository.delete(customer);
        return "customer with id: " + customerID + " has been deleted";
    }

    @Override
    public CustomerDTO getCustomer(Long customerID) {
        Customer customer = findEmployeeOrThrow(customerID);
        return CustomerMapper.mapCustomerToCustomerDTO(customer);
    }

    @Override
    public List<CustomerDTO> getCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream().map(
                (CustomerMapper::mapCustomerToCustomerDTO
                )).collect(Collectors.toList());
    }
}
