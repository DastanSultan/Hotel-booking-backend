package com.example.Hotel.controller;

import com.example.Hotel.dto.request.CreateGuestDto;
import com.example.Hotel.dto.response.GuestDto;
import com.example.Hotel.repository.GuestRepository;
import com.example.Hotel.service.GuestService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController{
    private final GuestService guestService;

    public GuestController(GuestService guestService){
        this.guestService = guestService;
    }

    // create guest
    @PostMapping
    public Long createGuest(@Valid @RequestBody CreateGuestDto createGuestDto){
        return guestService.createGuest(createGuestDto);
    }

    // get all
    @GetMapping
    public List<GuestDto> getAll(){
        return guestService.getAll();
    }

    // get booking by id
    @GetMapping("/{id}")
    public GuestDto getById(Long id){
        return guestService.getDtoById(id);
    }
}
