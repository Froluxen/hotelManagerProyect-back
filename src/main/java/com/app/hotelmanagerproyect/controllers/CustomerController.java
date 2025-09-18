package com.app.hotelmanagerproyect.controllers;

import com.app.hotelmanagerproyect.dtos.CustomerDTO;
import com.app.hotelmanagerproyect.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/customers")
@CrossOrigin("*")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerDTO> createCustomer(@RequestBody CustomerDTO customerDTO) {
        CustomerDTO savedEmployeeDTO = customerService.createCustomer(customerDTO);
        return new ResponseEntity<>(savedEmployeeDTO,  HttpStatus.CREATED);
    }
    @PutMapping("{id}")
    public ResponseEntity<CustomerDTO> updateEmployee(@PathVariable Long id, @RequestBody CustomerDTO employeeDTO){
        CustomerDTO savedEmployeeDTO = customerService.updateCustomer(id, employeeDTO);
        return new ResponseEntity<>(savedEmployeeDTO,  HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> getAllEmployees(){
        List<CustomerDTO> employeeDTOS = customerService.getCustomers();
        return ResponseEntity.ok(employeeDTOS);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<CustomerDTO> deleteEmployee(@PathVariable Long id){
        customerService.deleteCustomer(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("{id}")
    public ResponseEntity<CustomerDTO> getEmployeeById(@PathVariable Long id){
        CustomerDTO employeeDTO = customerService.getCustomer(id);
        return ResponseEntity.ok(employeeDTO);
    }
}
