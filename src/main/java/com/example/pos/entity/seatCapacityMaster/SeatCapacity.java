
package com.example.pos.entity.seatCapacityMaster;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "seat_capacities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatCapacity {

    @Id
    @Column(name = "capacity_id", nullable = false)
    private Long capacityId;

    @Column(name = "capacity_code", nullable = false, unique = true, length = 32)
    private String capacityCode;

    @Column(name = "capacity_name", nullable = false, length = 100)
    private String capacityName;

    @Column(name = "total_seats", nullable = false)
    private Integer totalSeats;
}
