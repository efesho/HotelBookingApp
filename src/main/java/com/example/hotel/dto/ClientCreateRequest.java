package com.example.hotel.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ClientCreateRequest(@NotBlank String firstName, @NotBlank String lastName,
                                  @Email String email,
                                  @Pattern(regexp = "^\\+?[0-9\\- ]{7,20}$") String phone,
                                  @Size(min = 6, message = "password too short") String password) {

}
