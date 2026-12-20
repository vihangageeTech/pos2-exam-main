package com.example.pos.repository;

import com.example.pos.entity.Reservation.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByBus_BusIdAndTravelDate(
            Long busId, LocalDate travelDate);
}