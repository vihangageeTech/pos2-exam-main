package com.example.pos.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateReservationRequestDto {

    @NotNull
    @Positive
    private Long busId;

    @NotNull
    private LocalDate travelDate;

    @NotEmpty
    private List<@NotNull @Positive Integer> seatNumbers;

    @NotNull
    @Valid
    private PassengerRequestDto passenger;
}