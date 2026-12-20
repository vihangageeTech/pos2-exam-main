package com.example.pos.service;

import com.example.pos.dto.*;
import com.example.pos.entity.Bus.Bus;
import com.example.pos.entity.busRoute.BusRoute;
import com.example.pos.entity.capacitySeatMaster.CapacitySeat;
import com.example.pos.entity.Reservation.Reservation;
import com.example.pos.entity.Reservation.ReservationStatus;
import com.example.pos.entity.Reservation.ReservedSeat;
import com.example.pos.entity.seatCapacityMaster.SeatCapacity;
import com.example.pos.mapper.BusReservationMapper;
import com.example.pos.network.ResponseData;
import com.example.pos.network.ResponseDataPack;
import com.example.pos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

import static com.example.pos.constant.MessageConstants.*;

@Service
@Transactional
@RequiredArgsConstructor
public class BusReservationServiceImpl {

    private final IBusRouteRepository routeRepository;
    private final IBusRepository busRepository;
    private final ISeatCapacityRepository capacityRepository;
    private final ICapacitySeatRepository capacitySeatRepository;
    private final IReservationRepository reservationRepository;
    private final IReservedSeatRepository reservedSeatRepository;
    private final BusReservationMapper mapper;

    public ResponseData<Map<String, Object>> createRoute(
            CreateRouteRequestDto request) {

        BusRoute route = mapper.toRouteEntity(request);

        if (route.getOrigin().equalsIgnoreCase(route.getDestination())) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, SAME_ORIGIN_DESTINATION);
        }

        if (routeRepository.existsByRouteCodeIgnoreCase(route.getRouteCode())) {
            return ResponseData.error(
                    HttpStatus.CONFLICT, DUPLICATE_ROUTE_CODE);
        }

        routeRepository.saveAndFlush(route);

        return ResponseData.created(
                mapper.toRouteResponse(route), ROUTE_CREATED);
    }

    public ResponseData<Map<String, Object>> createBus(
            CreateBusRequestDto request) {

        BusRoute route = routeRepository.findById(request.getRouteId())
                .orElse(null);

        if (route == null) {
            return ResponseData.error(HttpStatus.NOT_FOUND, ROUTE_NOT_FOUND);
        }

        if (!route.getActive()) {
            return ResponseData.error(HttpStatus.BAD_REQUEST, ROUTE_INACTIVE);
        }

        SeatCapacity capacity = capacityRepository
                .findById(request.getCapacityId()).orElse(null);

        if (capacity == null) {
            return ResponseData.error(HttpStatus.NOT_FOUND, CAPACITY_NOT_FOUND);
        }

        Bus bus = mapper.toBusEntity(request, route, capacity);

        if (busRepository.existsByRegistrationNumberIgnoreCase(
                bus.getRegistrationNumber())) {

            return ResponseData.error(
                    HttpStatus.CONFLICT, DUPLICATE_REGISTRATION);
        }

        busRepository.saveAndFlush(bus);

        return ResponseData.created(
                mapper.toBusResponse(bus), BUS_CREATED);
    }

    @Transactional(readOnly = true)
    public ResponseDataPack<BusAvailabilityResponseDto> getAvailableSeats(
            Long routeId, LocalDate date) {

        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Colombo"));

        if (date.isBefore(now.toLocalDate())) {
            return ResponseDataPack.error(HttpStatus.BAD_REQUEST, INVALID_DATE);
        }

        BusRoute route = routeRepository.findById(routeId).orElse(null);

        if (route == null) {
            return ResponseDataPack.error(HttpStatus.NOT_FOUND, ROUTE_NOT_FOUND);
        }

        if (!route.getActive()) {
            return ResponseDataPack.error(HttpStatus.BAD_REQUEST, ROUTE_INACTIVE);
        }

        List<BusAvailabilityResponseDto> result = new ArrayList<>();

        for (Bus bus : busRepository.findByRoute_IdAndActiveTrue(routeId)) {

            if (date.atTime(bus.getDepartureTime())
                    .isBefore(now.plusMinutes(10))) {
                continue;
            }

            List<Integer> available = getAvailableSeatNumbers(bus, date, now);

            result.add(mapper.toAvailabilityDto(bus, date, available));
        }

        return ResponseDataPack.success(result, AVAILABLE_SEATS_FETCHED);
    }

    public ResponseData<ReservationResponseDto> createReservation(
            CreateReservationRequestDto request) {

        Bus bus = busRepository.findBusForUpdate(request.getBusId())
                .orElse(null);

        if (bus == null) {
            return ResponseData.error(HttpStatus.NOT_FOUND, BUS_NOT_FOUND);
        }

        if (!bus.getActive()) {
            return ResponseData.error(HttpStatus.BAD_REQUEST, BUS_INACTIVE);
        }

        if (!bus.getRoute().getActive()) {
            return ResponseData.error(HttpStatus.BAD_REQUEST, ROUTE_INACTIVE);
        }

        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Colombo"));

        if (request.getTravelDate().isBefore(now.toLocalDate())) {
            return ResponseData.error(HttpStatus.BAD_REQUEST, INVALID_DATE);
        }

        if (request.getTravelDate().atTime(bus.getDepartureTime())
                .isBefore(now.plusMinutes(10))) {

            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, DEPARTURE_WINDOW_INVALID);
        }

        List<Integer> seats = request.getSeatNumbers();

        if (new HashSet<>(seats).size() != seats.size()) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, DUPLICATE_SEAT_IN_REQUEST);
        }

        List<Integer> validSeats = getCapacitySeats(bus);

        if (!validSeats.containsAll(seats)) {
            return ResponseData.error(
                    HttpStatus.BAD_REQUEST, INVALID_SEAT_NUMBER);
        }

        String mobile = request.getPassenger().getMobileNumber().trim();

        if (mobile.matches("07\\d{8}")) {
            mobile = "+94" + mobile.substring(1);
        }

        if (!mobile.matches("\\+947\\d{8}")) {
            return ResponseData.error(HttpStatus.BAD_REQUEST, INVALID_MOBILE);
        }

        List<Integer> available = getAvailableSeatNumbers(
                bus, request.getTravelDate(), now);

        if (!available.containsAll(seats)) {
            return ResponseData.error(HttpStatus.CONFLICT, SEAT_UNAVAILABLE);
        }

        Reservation reservation = mapper.toReservationEntity(
                request, bus, mobile, now);

        reservationRepository.save(reservation);

        List<ReservedSeat> reservedSeats = new ArrayList<>();

        for (Integer seat : seats) {
            reservedSeats.add(mapper.toReservedSeat(reservation, seat));
        }

        reservedSeatRepository.saveAll(reservedSeats);

        return ResponseData.created(
                mapper.toReservationResponseDto(reservation, seats),
                RESERVATION_CREATED);
    }

    private List<Integer> getCapacitySeats(Bus bus) {

        return capacitySeatRepository
                .findByCapacity_CapacityIdOrderBySeatNumberAsc(
                        bus.getCapacity().getCapacityId())
                .stream()
                .map(CapacitySeat::getSeatNumber)
                .toList();
    }

    private List<Integer> getAvailableSeatNumbers(
            Bus bus, LocalDate date, LocalDateTime now) {

        List<Integer> available = new ArrayList<>(getCapacitySeats(bus));

        List<Reservation> reservations = reservationRepository
                .findByBus_BusIdAndTravelDate(bus.getBusId(), date);

        for (Reservation reservation : reservations) {

            boolean confirmed = reservation.getReservationStatus()
                    == ReservationStatus.CONFIRMED;

            boolean held = reservation.getReservationStatus()
                    == ReservationStatus.HELD
                    && reservation.getExpiresAt().isAfter(now);

            if (confirmed || held) {

                List<Integer> occupied = reservedSeatRepository
                        .findByReservation_ReservationId(
                                reservation.getReservationId())
                        .stream()
                        .map(ReservedSeat::getSeatNumber)
                        .toList();

                available.removeAll(occupied);
            }
        }

        return available;
    }
}