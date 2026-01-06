package com.example.Hotel.service;

import com.example.Hotel.dto.request.CreateBookingDto;
import com.example.Hotel.dto.request.CreateRoomDto;
import com.example.Hotel.dto.response.BookingDto;
import com.example.Hotel.exception.custom.ResourseNotFoundException;
import com.example.Hotel.mapper.BookingMapper;
import com.example.Hotel.model.Booking;
import com.example.Hotel.model.Hotel;
import com.example.Hotel.model.Room;
import com.example.Hotel.repository.HotelRepository;
import com.example.Hotel.repository.RoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class RoomService{
    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;

    public RoomService(RoomRepository roomRepository, HotelRepository hotelRepository){
        this.roomRepository = roomRepository;
        this.hotelRepository = hotelRepository;
    }

    // create room
    public Long createRoom(CreateRoomDto createRoomDto){
        Room room = new Room(
                createRoomDto.getNumber(),
                createRoomDto.getTypeRoom(),
                createRoomDto.getPricePerNight()
        );
        roomRepository.save(room);
        return room.getId();
    }

    // add room to Booking
    public Long addRoomToBooking(Long roomId, CreateBookingDto createBookingDto){
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourseNotFoundException("Room not found"));
        Booking booking = new Booking(createBookingDto.getCheckInDate(),
                createBookingDto.getCheckOutDate());
        room.addBooking(booking);
        return booking.getId();
    }


    // set Hotel
    public Long setHotelToRoom(Long roomId, Long hotelId){
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourseNotFoundException("Room not found"));
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourseNotFoundException("Hotel not found"));
        room.setHotel(hotel);
        return hotel.getId();
    }

}
