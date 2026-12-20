package com.example.pos.repository;

import com.example.pos.entity.seatCapacityMaster.SeatCapacity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISeatCapacityRepository extends JpaRepository<SeatCapacity, Long> {

    Optional<SeatCapacity> findByCapacityNameIgnoreCase(String capacityName);
}