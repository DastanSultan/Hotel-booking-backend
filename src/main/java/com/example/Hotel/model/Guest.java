package com.example.Hotel.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Guest{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String email;

    @OneToMany(mappedBy = "guest")
    private List<Booking> bookings = new ArrayList<>();

    protected Guest(){}
    public Guest(String fullName, String email){
        this.fullName = fullName;
        this.email = email;
    }
    public void addBooking(Booking booking){
        if (!bookings.contains(booking)){
            bookings.add(booking);
            if (booking.getGuest() != this){
                booking.setGuest(this);
            }
        }
    }

    public Long getId( ){
        return id;
    }

    public String getFullName( ){
        return fullName;
    }

    public String getEmail( ){
        return email;
    }

    public List<Booking> getBookings( ){
        return bookings;
    }
}
