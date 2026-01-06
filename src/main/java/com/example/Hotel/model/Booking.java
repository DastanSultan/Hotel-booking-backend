package com.example.Hotel.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Booking{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @ManyToOne
    @JoinColumn(name = "guest_id")
    private Guest guest;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalPrice;

    protected Booking(){}
    public Booking(LocalDate checkInDate, LocalDate checkOutDate){
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public void setRoom(Room room){
        this.room = room;
    }

    public void setGuest(Guest guest){
        this.guest = guest;
    }

    public Long getId( ){
        return id;
    }

    public Room getRoom( ){
        return room;
    }

    public Guest getGuest( ){
        return guest;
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
