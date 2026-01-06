package com.example.Hotel.dto.response;

import java.util.ArrayList;
import java.util.List;

public class GuestDto{
    private final String fullName;
    private final String email;
    private List<BookingDto> bookingDtos = new ArrayList<>();
    public GuestDto(String fullName, String email, List<BookingDto> bookingDtos){
        this.fullName = fullName;
        this.email = email;
        this.bookingDtos = bookingDtos;
    }
    public String getFullName( ){
        return fullName;
    }

    public String getEmail( ){
        return email;
    }

    public List<BookingDto> getBookingDtos( ){
        return bookingDtos;
    }
}
