package com.example.pos.entity.Reservation;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "reserved_seats",
        uniqueConstraints = @UniqueConstraint(columnNames = {"reservation", "seat_number"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservedSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reserved_seat_id")
    private Long reservedSeatId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation", referencedColumnName = "reservation_id", nullable = false)
    private Reservation reservation;

    @Column(name = "seat_number", nullable = false)
    private Integer seatNumber;
}