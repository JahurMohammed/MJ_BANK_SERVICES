package com.fintech.customer.service.impl;


import com.fintech.customer.dto.request.CustomerRequest;
import com.fintech.customer.dto.request.CustomerUpdateRequest;
import com.fintech.customer.dto.response.CustomerPageResponse;
import com.fintech.customer.dto.response.CustomerResponse;
import com.fintech.customer.entity.Customer;
import com.fintech.customer.exception.CustomerAlreadyExistsException;
import com.fintech.customer.exception.ResourceNotFoundException;
import com.fintech.customer.mapper.CustomerMapper;
import com.fintech.customer.repository.CustomerRepository;
import com.fintech.customer.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerServiceImpl(
            CustomerRepository customerRepository,
            CustomerMapper customerMapper
    ) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    @Transactional
    public CustomerResponse createCustomer(CustomerRequest request) {

        if (customerRepository.existsByEmail(request.email())) {
            throw new CustomerAlreadyExistsException("Email already exists");
        }

        if (customerRepository.existsByMobileNumber(request.mobileNumber())) {
            throw new CustomerAlreadyExistsException("Mobile number already exists");
        }

        Customer customer = customerMapper.toEntity(request);

        Customer savedCustomer = customerRepository.save(customer);

        return customerMapper.toResponse(savedCustomer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with ID: " + id
                        )
                );

        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerPageResponse getAllCustomers(Pageable pageable) {

        Page<Customer> customerPage =
                customerRepository.findAll(pageable);

        Page<CustomerResponse> responsePage =
                customerPage.map(customerMapper::toResponse);

        return new CustomerPageResponse(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages(),
                responsePage.isLast()
        );
    }

    @Override
    @Transactional
    public CustomerResponse updateCustomer(
            Long id,
            CustomerUpdateRequest request
    ) {

        // 1. Find the existing customer
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with ID: " + id
                        )
                );

        // 2. Check duplicate email
        if (customerRepository.existsByEmailAndIdNot(
                request.email(), id)) {

            throw new CustomerAlreadyExistsException(
                    "Email already exists: " + request.email()
            );
        }

        // 3. Check duplicate mobile number
        if (customerRepository.existsByMobileNumberAndIdNot(
                request.mobileNumber(), id)) {

            throw new CustomerAlreadyExistsException(
                    "Mobile number already exists: "
                            + request.mobileNumber()
            );
        }

        // 4. Update allowed fields
        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setEmail(request.email());
        customer.setMobileNumber(request.mobileNumber());

        // 5. Save updated customer
        Customer updatedCustomer = customerRepository.save(customer);

        // 6. Convert entity to response
        return customerMapper.toResponse(updatedCustomer);
    }

    @Override
    @Transactional
    public void deleteCustomer(Long id) {

        // 1. Check whether customer exists
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with ID: " + id
                        )
                );

        // 2. Delete customer
        customerRepository.delete(customer);
    }
}

