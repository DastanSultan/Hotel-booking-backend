package com.example.Hotel.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Room{
     @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     @Column(nullable = false)
     private int number;
    @Column(nullable = false)
     private String typeRoom;
    @Column(nullable = false)
     private double pricePerNight;

     @ManyToOne
     @JoinColumn(name = "hotel_id")
    private Hotel hotel;

     @OneToMany(mappedBy = "room")
     private List<Booking> bookings = new ArrayList<>();

     protected Room(){}
     public Room(int number, String typeRoom, double pricePerNight){
         this.number = number;
         this.typeRoom = typeRoom;
         this.pricePerNight = pricePerNight;
     }

    public void setHotel(Hotel hotel){
        this.hotel = hotel;
    }
    public void addBooking(Booking booking){
         if (!bookings.contains(booking)){
             bookings.add(booking);
             if (booking.getRoom() != this){
                 booking.setRoom(this);
             }
         }
    }

    public Long getId( ){
        return id;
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

    public Hotel getHotel( ){
        return hotel;
    }

    public List<Booking> getBookings( ){
        return bookings;
    }
}
