package com.example.Hotel.mapper;

import com.example.Hotel.dto.response.BookingDto;
import com.example.Hotel.dto.response.GuestDto;
import com.example.Hotel.model.Guest;

import java.util.stream.Collectors;

public class GuestMapping{
    public static GuestDto toBookingDto(Guest guest){
        var getBookingDtos = guest.getBookings()
                .stream()
                .map(booking -> new BookingDto(
                        booking.getRoom().getNumber(),
                        booking.getGuest().getFullName(),
                        booking.getCheckInDate(),
                        booking.getCheckOutDate(),
                        booking.getTotalPrice()
                )).toList();
        return new GuestDto(guest.getFullName(), guest.getEmail(), getBookingDtos);
    }
}
