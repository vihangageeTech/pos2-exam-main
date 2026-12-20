package com.example.pos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DailyBusSummaryResponseDto {

    private Long busId;
    private String registrationNumber;
    private Long routeId;
    private String routeCode;
    private LocalTime departureTime;
    private LocalDate date;
    private Integer totalSeatCount;
    private Integer confirmedReservationCount;
    private Integer confirmedSeatCount;
    private Integer heldSeatCount;
    private Integer availableSeatCount;
    private BigDecimal confirmedBookingAmount;
}