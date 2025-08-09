package com.tnsif.customerservice.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tnsif.customerservice.entity.Customer;

public interface CustomerRepositary extends JpaRepository<Customer, Integer> {

}