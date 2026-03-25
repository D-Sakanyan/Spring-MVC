package com.example.hotel.controller;

import com.example.hotel.dto.HotelDto;
import com.example.hotel.service.HotelCRUDService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class HotelRestController {
    private final HotelCRUDService hotelService;

    @GetMapping(path = "/hotels")
    @ResponseBody
    public List<HotelDto> getAll() {
        return hotelService.getAll().stream().toList(); // JSON
    }

    @GetMapping(path = "/hotels/{id}")
    @ResponseBody
    public HotelDto getById(@PathVariable Long id) {
        return hotelService.getById(id); // JSON
    }

    @PostMapping("/hotels")
    @ResponseBody
    public HotelDto create(@RequestBody HotelDto hotelDto) {
        return hotelService.create(hotelDto);
    }

    @PutMapping("/hotels/{id}")
    @ResponseBody
    public HotelDto update(@PathVariable Long id, @RequestBody HotelDto hotelDto) {
        hotelDto.setId(id);
        return hotelService.put(hotelDto);
    }

    @DeleteMapping("/hotels/{id}")
    @ResponseBody
    public void delete(@PathVariable Long id) {
        hotelService.deleteById(id);
    }
}
