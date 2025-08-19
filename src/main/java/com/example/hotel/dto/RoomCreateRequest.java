package com.example.hotel.dto;

import com.example.hotel.model.RoomType;
import jakarta.validation.constraints.NotNull;

public record RoomCreateRequest(@NotNull Integer number, @NotNull RoomType type) {

}
