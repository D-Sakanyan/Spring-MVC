package com.example.hotel.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class HotelDto {
    private Long id;
    private String name;
    private Integer stars;
    private String description;
}
