package com.example.Hotel.dto.response;

import java.util.ArrayList;
import java.util.List;

public class HotelDto{
    private final String name;
    private final String address;
    private List<RoomDto> roomDtos;
    public HotelDto(String name, String address, List<RoomDto> roomDtos){
        this.name = name;
        this.address = address;
        this.roomDtos = roomDtos;
    }

    public String getName( ){
        return name;
    }

    public String getAddress( ){
        return address;
    }

    public List<RoomDto> getRooms( ){
        return roomDtos;
    }
}
