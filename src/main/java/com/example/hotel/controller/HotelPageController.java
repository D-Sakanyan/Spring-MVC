package com.example.hotel.controller;

import com.example.hotel.dto.HotelDto;
import com.example.hotel.service.HotelCRUDService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class HotelPageController {
    private final HotelCRUDService hotelService;

    @GetMapping(path = "/")
    public String getAll(Model model) {
        model.addAttribute("hotels", hotelService.getAll());
        model.addAttribute("newHotel", new HotelDto()); // форма добавления
        return "hotels";
    }

    @GetMapping(path = "/api/v1/hotel/{id}")
    public String getById(Model model, @PathVariable("id") Long id) {
        model.addAttribute("hotel", hotelService.getById(id));
        return "hotel";
    }

    @PostMapping("/api/v1/hotel")
    public String post(@ModelAttribute("newHotel") HotelDto hotelDto) {
        hotelService.create(hotelDto);
        return "redirect:/";
    }

    @DeleteMapping("/api/v1/hotel/{id}")
    public String deleteById(@ModelAttribute("hotels") @PathVariable("id") Long id) {
        hotelService.deleteById(id);
        return "redirect:/";
    }

    @PutMapping("/api/v1/hotel/{id}")
    public ResponseEntity<HotelDto> put(@PathVariable("id") Long id,
                                        @RequestBody HotelDto hotelDto) {
        hotelDto.setId(id);
        return ResponseEntity.ok(hotelService.put(hotelDto));
    }
}
