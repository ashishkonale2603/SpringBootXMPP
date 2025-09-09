package com.example.openfiremessaging.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MessageDto {

    @NotBlank(message = "Recipient 'to' field cannot be blank")
    private String to;

    @NotBlank(message = "'body' field cannot be blank")
    private String body;

    // The user's password is required to create a temporary connection on their behalf.
    @NotBlank(message = "'password' field cannot be blank")
    private String password;
}

