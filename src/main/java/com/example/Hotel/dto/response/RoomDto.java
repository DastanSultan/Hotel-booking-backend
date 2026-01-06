package com.example.Hotel.dto.response;

import java.util.List;

public class RoomDto{

    private final int number;
    private final String typeRoom;
    private final double pricePerNight;
    private final String hotelName;
    private final List<BookingDto> bookings;
    public RoomDto(int number,
                   String typeRoom,
                   double pricePerNight,
                   String hotelName,
                   List<BookingDto> bookings){
        this.number = number;
        this.typeRoom = typeRoom;
        this.pricePerNight = pricePerNight;
        this.hotelName = hotelName;
        this.bookings = bookings;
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

    public String getHotelName( ){
        return hotelName;
    }

    public List<BookingDto> getBookings( ){
        return bookings;
    }
}
