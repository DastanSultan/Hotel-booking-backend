package com.example.Hotel.controller;

import com.example.Hotel.dto.request.CreateHotelDto;
import com.example.Hotel.service.HotelService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hotels")
public class HotelController{
    private final HotelService hotelService;

    public HotelController(HotelService hotelService){
        this.hotelService = hotelService;
    }

    // create hotel
    @PostMapping
    public void createHotel(@Valid @RequestBody CreateHotelDto createHotelDto){
        hotelService.createHotel(createHotelDto);
    }

    // add room to hotel
    @PostMapping("/{hotelId}/rooms/{roomId}")
    public void addRoomToHotel(@PathVariable Long hotelId, @PathVariable Long roomId){
        hotelService.addRoomToHotel(roomId, hotelId);
    }

    @PostMapping("/{id}")
    public void getHotelById(@PathVariable Long id){
        hotelService.getHotelById(id);
    }
}
