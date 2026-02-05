package com.example.CustomerApp.repository;

import com.example.CustomerApp.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // for search
    List<Customer> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContainingIgnoreCase(
            String name, String email, String phone
    );

    // to check duplicate email
    Optional<Customer> findByEmail(String email);
}
