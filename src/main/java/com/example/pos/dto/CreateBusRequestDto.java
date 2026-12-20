package com.example.pos.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateBusRequestDto {

    @NotBlank
    @Size(max = 32)
    private String registrationNumber;

    @NotNull
    @Positive
    private Long routeId;

    @NotNull
    @Positive
    private Long capacityId;

    @NotNull
    @JsonFormat(pattern = "HH:mm")
    private LocalTime departureTime;

    @NotNull
    private Boolean active;
}