package com.example.pos.mapper;

import com.example.pos.dto.BusAvailabilityResponseDto;
import com.example.pos.dto.CreateBusRequestDto;
import com.example.pos.dto.CreateReservationRequestDto;
import com.example.pos.dto.CreateRouteRequestDto;
import com.example.pos.dto.PassengerRequestDto;
import com.example.pos.dto.ReservationResponseDto;
import com.example.pos.entity.Bus.Bus;
import com.example.pos.entity.busRoute.BusRoute;
import com.example.pos.entity.Reservation.Reservation;
import com.example.pos.entity.Reservation.ReservationStatus;
import com.example.pos.entity.Reservation.ReservedSeat;
import com.example.pos.entity.seatCapacityMaster.SeatCapacity;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Component
public class BusReservationMapper {

    public BusRoute toRouteEntity(CreateRouteRequestDto dto) {
        if (dto == null) {
            return null;
        }

        BusRoute entity = new BusRoute();
        entity.setRouteCode(dto.getRouteCode().trim().toUpperCase(Locale.ROOT));
        entity.setOrigin(dto.getOrigin().trim());
        entity.setDestination(dto.getDestination().trim());
        entity.setFarePerSeat(dto.getFarePerSeat());
        entity.setActive(dto.getActive());

        return entity;
    }

    public Map<String, Object> toRouteResponse(BusRoute entity) {
        if (entity == null) {
            return null;
        }

        return Map.of(
                "routeId", entity.getId(),
                "routeCode", entity.getRouteCode(),
                "origin", entity.getOrigin(),
                "destination", entity.getDestination(),
                "farePerSeat", entity.getFarePerSeat(),
                "active", entity.getActive()
        );
    }

    public Bus toBusEntity(CreateBusRequestDto dto, BusRoute route, SeatCapacity capacity) {
        if (dto == null) {
            return null;
        }

        Bus entity = new Bus();
        entity.setRegistrationNumber(dto.getRegistrationNumber().trim().toUpperCase(Locale.ROOT));
        entity.setRoute(route);
        entity.setCapacity(capacity);
        entity.setDepartureTime(dto.getDepartureTime());
        entity.setActive(dto.getActive());

        return entity;
    }

    public Map<String, Object> toBusResponse(Bus entity) {
        if (entity == null) {
            return null;
        }

        return Map.of(
                "busId", entity.getBusId(),
                "registrationNumber", entity.getRegistrationNumber(),
                "routeId", entity.getRoute().getId(),
                "capacityId", entity.getCapacity().getCapacityId(),
                "departureTime", entity.getDepartureTime(),
                "active", entity.getActive()
        );
    }

    public BusAvailabilityResponseDto toAvailabilityDto(
            Bus entity, LocalDate date, List<Integer> seats) {
        if (entity == null) {
            return null;
        }

        return new BusAvailabilityResponseDto(
                entity.getBusId(),
                entity.getRegistrationNumber(),
                entity.getRoute().getId(),
                entity.getRoute().getRouteCode(),
                entity.getRoute().getOrigin(),
                entity.getRoute().getDestination(),
                entity.getDepartureTime(),
                date,
                entity.getRoute().getFarePerSeat(),
                entity.getCapacity().getTotalSeats(),
                seats.size(),
                seats
        );
    }

    public Reservation toReservationEntity(
            CreateReservationRequestDto dto,
            Bus bus,
            String mobile,
            LocalDateTime now) {
        if (dto == null) {
            return null;
        }

        Reservation entity = new Reservation();
        entity.setBus(bus);
        entity.setTravelDate(dto.getTravelDate());
        entity.setPassengerFullName(dto.getPassenger().getFullName().trim());
        entity.setPassengerMobileNumber(mobile);
        entity.setPassengerEmail(dto.getPassenger().getEmail());
        entity.setReservationStatus(ReservationStatus.HELD);
        entity.setReservedAt(now);
        entity.setExpiresAt(now.plusMinutes(10));
        entity.setFarePerSeat(bus.getRoute().getFarePerSeat());
        entity.setTotalAmount(entity.getFarePerSeat().multiply(
                BigDecimal.valueOf(dto.getSeatNumbers().size())));

        return entity;
    }

    public ReservedSeat toReservedSeat(Reservation reservation, Integer seatNumber) {
        if (reservation == null) {
            return null;
        }

        ReservedSeat entity = new ReservedSeat();
        entity.setReservation(reservation);
        entity.setSeatNumber(seatNumber);

        return entity;
    }

    public ReservationResponseDto toReservationResponseDto(
            Reservation entity, List<Integer> seats) {
        if (entity == null) {
            return null;
        }

        PassengerRequestDto passenger = new PassengerRequestDto(
                entity.getPassengerFullName(),
                entity.getPassengerMobileNumber(),
                entity.getPassengerEmail()
        );

        return new ReservationResponseDto(
                entity.getReservationId(),
                entity.getBus().getBusId(),
                entity.getBus().getRegistrationNumber(),
                entity.getBus().getRoute().getId(),
                entity.getBus().getRoute().getRouteCode(),
                entity.getTravelDate(),
                seats,
                passenger,
                entity.getFarePerSeat(),
                entity.getTotalAmount(),
                entity.getReservationStatus(),
                entity.getReservedAt(),
                entity.getExpiresAt(),
                entity.getConfirmedAt()
        );
    }
}