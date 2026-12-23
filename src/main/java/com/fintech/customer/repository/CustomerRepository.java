package com.fintech.customer.repository;

import com.fintech.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface  CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByCustomerReference(String customerReference);

    Optional<Customer> findByEmail(String email);

    Optional<Customer> findByMobileNumber(String mobileNumber);

    boolean existsByEmail(String email);

    boolean existsByMobileNumber(String mobileNumber);
    boolean existsByEmailAndIdNot(String email, Long id);

    boolean existsByMobileNumberAndIdNot(
            String mobileNumber,
            Long id
    );
}
