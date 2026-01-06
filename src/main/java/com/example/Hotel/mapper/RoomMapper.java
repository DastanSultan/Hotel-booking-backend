package com.example.Hotel.mapper;

import com.example.Hotel.dto.response.BookingDto;
import com.example.Hotel.dto.response.RoomDto;
import com.example.Hotel.model.Room;

import java.util.stream.Collectors;

public class RoomMapper{
    public static RoomDto roomDto(Room room){
        var bookings = room.getBookings()
                .stream()
                .map(booking -> new BookingDto(
                        booking.getRoom().getNumber(),
                        booking.getRoom().getTypeRoom(),
                        booking.getCheckInDate(),
                        booking.getCheckOutDate(),
                        booking.getTotalPrice()
                )).collect(Collectors.toList());
        return new RoomDto(room.getNumber(),
                room.getTypeRoom(),
                room.getPricePerNight(),
                room.getHotel().getName(),
                bookings);
    }
}
