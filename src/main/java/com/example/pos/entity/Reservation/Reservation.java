package com.example.pos.entity.Reservation;

import com.example.pos.entity.Bus.Bus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "reservations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reservation_id", nullable = false)
    private Long reservationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bus", referencedColumnName = "bus_id", nullable = false)
    private Bus bus;

    @Column(name = "travel_date", nullable = false)
    private LocalDate travelDate;

    @Column(name = "passenger_full_name", nullable = false)
    private String passengerFullName;

    @Column(name = "passenger_mobile_number", nullable = false, length = 20)
    private String passengerMobileNumber;

    @Column(name = "passenger_email", length = 120)
    private String passengerEmail;

    @Enumerated(EnumType.STRING)
    @Column(name = "reservation_status", nullable = false, length = 20)
    private ReservationStatus reservationStatus;

    @Column(name = "reserved_at", nullable = false)
    private LocalDateTime reservedAt;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "confirmed_at")
    private LocalDateTime confirmedAt;

    @Column(name = "fare_per_seat", nullable = false)
    private BigDecimal farePerSeat;

    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;
}