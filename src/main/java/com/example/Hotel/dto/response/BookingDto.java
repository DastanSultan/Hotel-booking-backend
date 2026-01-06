package com.example.Hotel.dto.response;


import java.time.LocalDate;

public class BookingDto{
    private int roomNumber;
    private String guestName;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalPrice;
    public BookingDto(int roomNumber, String guestName, LocalDate checkInDate, LocalDate checkOutDate, double totalPrice){
        this.roomNumber = roomNumber;
        this.guestName = guestName;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
    }

    public void setRoomDto(int roomNumber){
        this.roomNumber = roomNumber;
    }

    public void setGuestDto(String guestName){
        this.guestName = guestName;
    }

    public int getRoomNumber( ){
        return roomNumber;
    }

    public String getGuestName( ){
        return guestName;
    }

    public LocalDate getCheckInDate( ){
        return checkInDate;
    }

    public LocalDate getCheckOutDate( ){
        return checkOutDate;
    }

    public double getTotalPrice( ){
        return totalPrice;
    }
}
