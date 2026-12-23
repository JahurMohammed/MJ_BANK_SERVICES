package com.fintech.customer.service;


import com.fintech.customer.dto.request.CustomerRequest;
import com.fintech.customer.dto.request.CustomerUpdateRequest;
import com.fintech.customer.dto.response.CustomerPageResponse;
import com.fintech.customer.dto.response.CustomerResponse;
import org.springframework.data.domain.Pageable;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest request);
    CustomerResponse getCustomerById(Long id);
    CustomerPageResponse getAllCustomers(Pageable pageable);
    CustomerResponse updateCustomer(Long id, CustomerUpdateRequest request);
    void deleteCustomer(Long id);
}

