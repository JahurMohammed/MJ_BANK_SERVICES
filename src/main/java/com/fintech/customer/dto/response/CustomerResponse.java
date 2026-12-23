package com.fintech.customer.dto.response;



import com.fintech.customer.entity.CustomerStatus;

import java.time.LocalDateTime;

public record CustomerResponse(
        Long id,
        String customerReference,
        String firstName,
        String lastName,
        String email,
        String mobileNumber,
        CustomerStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

