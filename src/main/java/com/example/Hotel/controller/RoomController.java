package com.example.Hotel.controller;

import com.example.Hotel.dto.request.CreateBookingDto;
import com.example.Hotel.dto.request.CreateRoomDto;
import com.example.Hotel.service.HotelService;
import com.example.Hotel.service.RoomService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController{
    private final RoomService roomService;

    public RoomController(RoomService roomService){
        this.roomService = roomService;
    }

    // create room
    @PostMapping
    public void createRoom(@RequestBody CreateRoomDto createRoomDto){
        roomService.createRoom(createRoomDto);
    }

    // add room to Booking
    @PostMapping("/{roomId}/bookings/{bookingId}")
    public void addRoomToBooking(@PathVariable Long roomId, @RequestBody CreateBookingDto createBookingDto){
        roomService.addRoomToBooking(roomId, createBookingDto);
    }
}
