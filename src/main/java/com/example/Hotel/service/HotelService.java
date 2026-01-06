package com.example.Hotel.service;

import com.example.Hotel.dto.request.CreateHotelDto;
import com.example.Hotel.dto.response.HotelDto;
import com.example.Hotel.exception.custom.ResourseNotFoundException;
import com.example.Hotel.mapper.RoomMapper;
import com.example.Hotel.model.Hotel;
import com.example.Hotel.model.Room;
import com.example.Hotel.repository.HotelRepository;
import com.example.Hotel.repository.RoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class HotelService{
    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;

    public HotelService(HotelRepository hotelRepository, RoomRepository roomRepository){
        this.hotelRepository = hotelRepository;
        this.roomRepository = roomRepository;
    }

    // create Hotel
    public Long createHotel(CreateHotelDto createHotelDto){
        Hotel hotel = new Hotel(createHotelDto.getName(), createHotelDto.getAddress());
        hotelRepository.save(hotel);
        return hotel.getId();
    }

    // add room to hotel
    public Long addRoomToHotel(Long roomId, Long hotelId){
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourseNotFoundException("Room not found"));
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourseNotFoundException("Hotel not found"));
        room.setHotel(hotel);
        return hotel.getId();
    }

    // get hotel by id
    public HotelDto getHotelById(Long hotelId){
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourseNotFoundException("Hotel not found"));
        return new HotelDto(
                hotel.getName(),
                hotel.getAddress(),
                hotel.getRooms()
                        .stream()
                        .map(RoomMapper::roomDto)
                        .toList()
                );
    }
}
