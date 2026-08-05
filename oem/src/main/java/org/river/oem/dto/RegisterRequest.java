package org.river.oem.dto;

public record RegisterRequest (
        String username,
        String password,
        String role,
        String phoneNumber,
        String parentUserName,
        String storeId,
        String emailId
){ }
