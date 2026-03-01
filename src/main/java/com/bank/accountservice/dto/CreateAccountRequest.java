package com.bank.accountservice.dto;

import lombok.Data;

@Data
public class CreateAccountRequest {
    private Long userId;
    private String accountType;
}
