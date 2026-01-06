package com.example.Hotel.service;

import com.example.Hotel.dto.request.CreateBookingDto;
import com.example.Hotel.dto.response.BookingDto;
import com.example.Hotel.exception.custom.ResourseNotFoundException;
import com.example.Hotel.mapper.BookingMapper;
import com.example.Hotel.model.Booking;
import com.example.Hotel.model.Guest;
import com.example.Hotel.model.Room;
import com.example.Hotel.repository.BookingRepository;
import com.example.Hotel.repository.GuestRepository;
import com.example.Hotel.repository.RoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class BookingService{
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final GuestRepository guestRepository;

    public BookingService(BookingRepository bookingRepository, RoomRepository roomRepository, GuestRepository guestRepository){
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.guestRepository = guestRepository;
    }

    // create Booking
    public Long createBooking(CreateBookingDto createBookingDto){
        Room room = roomRepository.findById(createBookingDto.getRoomId())
                .orElseThrow(() -> new ResourseNotFoundException("Room not found"));
        Guest guest = guestRepository.findById(createBookingDto.getGuestId())
                .orElseThrow(() -> new ResourseNotFoundException("Guest not found"));
        Booking booking = new Booking(createBookingDto.getCheckInDate(), createBookingDto.getCheckOutDate());
        booking.setGuest(guest);
        booking.setRoom(room);
        bookingRepository.save(booking);
        return booking.getId();
    }

    // get all booking
    public List<BookingDto> getAllBooking(){
        return bookingRepository.findAll()
                .stream()
                .map(BookingMapper::toBookingDto)
                .toList();
    }

    // get booking by guest Id
    public BookingDto getByGuestId(Long guestId){
        Guest guest = guestRepository.findById(guestId)
                .orElseThrow(() -> new ResourseNotFoundException("Guest not found"));
        return (BookingDto) guest.getBookings()
                .stream()
                .map(BookingMapper::toBookingDto)
                .toList();
    }

    // get booking by room id
    public BookingDto getByRoomId(Long roomId){
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourseNotFoundException("Room not found"));
        return (BookingDto) room.getBookings()
                .stream()
                .map(BookingMapper::toBookingDto)
                .toList();
    }
}
