
package com.example.pos.entity.Bus;

import com.example.pos.entity.busRoute.BusRoute;
import com.example.pos.entity.seatCapacityMaster.SeatCapacity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "buses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bus_id")
    private Long busId;

    @Column(name = "registration_number", nullable = false, unique = true, length = 50)
    private String registrationNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_id", nullable = false)
    private BusRoute route;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "capacity_id", nullable = false)
    private SeatCapacity capacity;

    @Column(name = "departure_time", nullable = false)
    private LocalTime departureTime;

    @Column(name = "active", nullable = false)
    private Boolean active = true;
}
