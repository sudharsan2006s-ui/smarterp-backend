package com.smarterp.smarterp.repository;
import com.smarterp.smarterp.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
