package com.example.Hotel.mapper;

import com.example.Hotel.dto.response.BookingDto;
import com.example.Hotel.model.Booking;

public class BookingMapper{
    public static BookingDto toBookingDto(Booking booking){
        return new BookingDto(
                booking.getRoom().getNumber(),
                booking.getGuest().getFullName() ,
                booking.getCheckInDate(),
                booking.getCheckOutDate(),
                booking.getTotalPrice());
    }
}
