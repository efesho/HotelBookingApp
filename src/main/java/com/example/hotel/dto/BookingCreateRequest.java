package com.example.hotel.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record BookingCreateRequest(@NotNull Long clientId, @NotNull Long roomId,
                                   @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$") String startDate,
                                   @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$") String endDate) {

}
