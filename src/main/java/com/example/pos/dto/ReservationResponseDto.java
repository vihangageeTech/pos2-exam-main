package com.example.pos.dto;

import com.example.pos.entity.Reservation.ReservationStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {

    private Long reservationId;
    private Long busId;
    private String registrationNumber;
    private Long routeId;
    private String routeCode;
    private LocalDate travelDate;
    private List<Integer> seatNumbers;
    private PassengerRequestDto passenger;
    private BigDecimal farePerSeat;
    private BigDecimal totalAmount;
    private ReservationStatus status;
    private LocalDateTime reservedAt;
    private LocalDateTime expiresAt;
    private LocalDateTime confirmedAt;
}