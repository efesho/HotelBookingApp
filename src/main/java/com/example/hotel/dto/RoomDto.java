package com.example.hotel.dto;

import com.example.hotel.model.RoomStatus;
import com.example.hotel.model.RoomType;

public record RoomDto(Long id, Integer number, RoomType type, RoomStatus status) {

}
