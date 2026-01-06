package com.example.Hotel.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class CreateBookingDto{
    @Positive(message = "Room id can not be empty")
    private Long roomId;
    @Positive(message = "Guest id can not be empty")
    private Long guestId;
    @NotNull (message = "Check in date can not be empty")
    private LocalDate checkInDate;
    @NotNull(message = "Check out date can not be empty")
    private LocalDate checkOutDate;

    public CreateBookingDto(Long roomId, Long guestId, LocalDate checkInDate, LocalDate checkOutDate){
        this.roomId = roomId;
        this.guestId = guestId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public Long getGuestId( ){
        return guestId;
    }

    public Long getRoomId( ){
        return roomId;
    }

    public LocalDate getCheckInDate( ){
        return checkInDate;
    }

    public LocalDate getCheckOutDate( ){
        return checkOutDate;
    }

}
