package com.example.pos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BusAvailabilityResponseDto {

    private Long busId;
    private String registrationNumber;
    private Long routeId;
    private String routeCode;
    private String origin;
    private String destination;
    private LocalTime departureTime;
    private LocalDate travelDate;
    private BigDecimal farePerSeat;
    private Integer totalSeatCount;
    private Integer availableSeatCount;
    private List<Integer> availableSeatNumbers;
}