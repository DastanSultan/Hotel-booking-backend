package com.example.Hotel.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class CreateRoomDto{

    @NotBlank(message = "Number must not be negative")
    private int number;
    @NotBlank(message = "Type room must not be negative")
    private String typeRoom;
    @Positive(message = "Price must not be negative")
    private double pricePerNight;

    public CreateRoomDto(int number, String typeRoom, double pricePerNight){
        this.number = number;
        this.typeRoom = typeRoom;
        this.pricePerNight = pricePerNight;
    }
    public int getNumber( ){
        return number;
    }

    public String getTypeRoom( ){
        return typeRoom;
    }

    public double getPricePerNight( ){
        return pricePerNight;
    }

}
