package com.example.pos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PassengerRequestDto {

    @NotBlank
    @Size(max = 120)
    private String fullName;

    @NotBlank(message = "Use:- 07XXXXXXXX or +947XXXXXXXX ")
    private String mobileNumber;

    @Email
    @Size(max = 120)
    private String email;
}