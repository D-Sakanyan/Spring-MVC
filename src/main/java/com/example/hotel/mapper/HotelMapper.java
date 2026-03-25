package com.example.hotel.mapper;

import com.example.hotel.dto.HotelDto;
import com.example.hotel.entity.Hotel;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface HotelMapper {
    Hotel mapToEntity(HotelDto hotelDto);
    HotelDto mapToDto(Hotel hotel);
    List<HotelDto> mapToDtoList(List<Hotel> hotel);
}
