package com.example.Hotel.mapper;

import com.example.Hotel.dto.response.BookingDto;
import com.example.Hotel.dto.response.HotelDto;
import com.example.Hotel.dto.response.RoomDto;
import com.example.Hotel.model.Hotel;

import java.util.stream.Collectors;

public class HotelMapper{
    public HotelDto hotelDto(Hotel hotel){
        var roomdto = hotel.getRooms()
                .stream()
                .map(room -> new RoomDto(
                        room.getNumber(),
                        room.getTypeRoom(),
                        room.getPricePerNight(),
                        room.getHotel().getName(),
                        room.getBookings()
                                .stream()
                                .map(booking -> new BookingDto(
                                        booking.getRoom().getNumber(),
                                        booking.getGuest().getFullName(),
                                        booking.getCheckInDate(),
                                        booking.getCheckOutDate(), booking.getTotalPrice()
                                )).collect(Collectors.toList())
                )).collect(Collectors.toList());
        return new HotelDto(hotel.getName(), hotel.getAddress(), roomdto);
    }
}
