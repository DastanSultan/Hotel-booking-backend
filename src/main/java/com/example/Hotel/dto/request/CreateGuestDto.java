package com.example.Hotel.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CreateGuestDto{
    @NotBlank (message = "Name can not be empty")
    private String fullName;

    @NotBlank (message = "Email can not be empty")
    private String email;

    public CreateGuestDto(String fullName, String email){
        this.fullName = fullName;
        this.email = email;
    }

    public String getFullName( ){
        return fullName;
    }

    public String getEmail( ){
        return email;
    }
}
