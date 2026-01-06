package com.example.Hotel.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Hotel {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @OneToMany(mappedBy = "hotel")
    private List<Room> rooms = new ArrayList<>();

    protected Hotel(){}
    public Hotel(String name, String address){
        this.name = name;
        this.address = address;
    }

    public void addRoom(Room room){
        if (!rooms.contains(room)){
            rooms.add(room);
            if (room.getHotel() != this){
                room.setHotel(this);
            }
        }
    }

    public Long getId( ){
        return id;
    }

    public String getName( ){
        return name;
    }

    public String getAddress( ){
        return address;
    }

    public List<Room> getRooms( ){
        return rooms;
    }
}
