package com.example.pos.repository;

import com.example.pos.entity.Reservation.ReservedSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IReservedSeatRepository extends JpaRepository<ReservedSeat, Long> {

    List<ReservedSeat> findByReservation_ReservationId(Long reservationId);
}