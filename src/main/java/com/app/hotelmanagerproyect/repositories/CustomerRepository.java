package com.app.hotelmanagerproyect.repositories;

import com.app.hotelmanagerproyect.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
