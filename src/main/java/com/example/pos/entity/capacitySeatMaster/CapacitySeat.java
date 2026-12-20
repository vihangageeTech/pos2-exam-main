package com.example.pos.entity.capacitySeatMaster;

import com.example.pos.entity.seatCapacityMaster.SeatCapacity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "capacity_seats",
        uniqueConstraints = @UniqueConstraint(columnNames = {"capacity_id", "seat_number"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CapacitySeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "capacity_id", nullable = false)
    private SeatCapacity capacity;

    @Column(name = "seat_number", nullable = false)
    private Integer seatNumber;
}