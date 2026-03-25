package com.example.hotel.service;

import com.example.hotel.dto.HotelDto;
import com.example.hotel.entity.Hotel;
import com.example.hotel.mapper.HotelMapper;
import com.example.hotel.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
@Service
public class HotelCRUDService implements CRUDService<HotelDto> {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    @Override
    public HotelDto getById(Long id) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow();
        return hotelMapper.mapToDto(hotel);
    }

    @Override
    public Collection<HotelDto> getAll() {
        List<Hotel> hotel = hotelRepository.findAll();
        return hotelMapper.mapToDtoList(hotel);
    }

    @Override
    public HotelDto create(HotelDto hotelDto) {
        Hotel hotel = hotelMapper.mapToEntity(hotelDto);
        hotelRepository.save(hotel);
        return hotelMapper.mapToDto(hotel);
    }

    @Override
    public HotelDto put(HotelDto hotelDto) {
        Hotel hotel = hotelMapper.mapToEntity(hotelDto);
        hotelRepository.save(hotel);
        return hotelMapper.mapToDto(hotel);
    }

    @Override
    public void deleteById(Long id) {
        hotelRepository.deleteById(id);
    }
}
