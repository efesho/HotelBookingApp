package com.example.hotel.dto;

import com.example.hotel.model.BookingStatus;

public record BookingDto(Long id, Long clientId, Long roomId, String startDate, String endDate,
                         BookingStatus status) {

}
