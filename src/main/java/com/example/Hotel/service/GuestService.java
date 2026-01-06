package com.example.Hotel.service;

import com.example.Hotel.dto.request.CreateGuestDto;
import com.example.Hotel.dto.response.GuestDto;
import com.example.Hotel.exception.custom.ResourseNotFoundException;
import com.example.Hotel.mapper.GuestMapping;
import com.example.Hotel.model.Guest;
import com.example.Hotel.repository.GuestRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class GuestService{
    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository){
        this.guestRepository = guestRepository;
    }

    // get all
    public List<GuestDto> getAll(){
        return guestRepository.findAll()
                .stream()
                .map(GuestMapping::toBookingDto)
                .toList();
    }

    // create guest
    public Long createGuest(CreateGuestDto createGuestDto){
        Guest guest = new Guest(createGuestDto.getFullName(), createGuestDto.getEmail());
        guestRepository.save(guest);
        return guest.getId();
    }

    // get booking by id
    public GuestDto getDtoById(Long guestId){
        Guest guest = guestRepository.findById(guestId)
                .orElseThrow(() -> new ResourseNotFoundException("Guest not found"));
        return GuestMapping.toBookingDto(guest);
    }
}
