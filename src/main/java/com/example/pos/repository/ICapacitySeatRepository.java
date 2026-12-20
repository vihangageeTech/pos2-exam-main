package com.example.pos.repository;

import com.example.pos.entity.capacitySeatMaster.CapacitySeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICapacitySeatRepository extends JpaRepository<CapacitySeat, Long> {

    List<CapacitySeat> findByCapacity_CapacityIdOrderBySeatNumberAsc(Long capacityId);
}