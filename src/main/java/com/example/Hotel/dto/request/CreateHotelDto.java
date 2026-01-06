package com.example.Hotel.dto.request;

import jakarta.validation.constraints.NotBlank;
public class CreateHotelDto{
    @NotBlank(message = "Name can not be empty")
    private String name;
    @NotBlank(message = "Address can not be empty")
    private String address;

    public CreateHotelDto(String name, String address){
        this.name = name;
        this.address = address;
    }

    public String getName( ){
        return name;
    }

    public String getAddress( ){
        return address;
    }
}
