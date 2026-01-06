package com.example.Hotel.controller;

import com.example.Hotel.dto.request.CreateBookingDto;
import com.example.Hotel.dto.response.BookingDto;
import com.example.Hotel.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController{
    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    @PostMapping
    public void createBooking(@Valid @RequestBody CreateBookingDto createBookingDto){
        bookingService.createBooking(
                createBookingDto
        );
    }


    // get all booking
    @GetMapping
    public List<BookingDto> getAllBooking(){
        return bookingService.getAllBooking();
    }

    // get booking by guest Id
    @GetMapping("/{guestId}")
    public BookingDto getAllByGuestId(@PathVariable Long guestId){
        return bookingService.getByGuestId(guestId);
    }

    // get booking by room id
    @GetMapping("/{roomId}")
    public BookingDto getRoomById(@PathVariable Long roomId){
        return bookingService.getByRoomId(roomId);
    }


}
