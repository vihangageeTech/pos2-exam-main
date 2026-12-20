package com.example.pos.controller;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.*;
import com.example.pos.network.ApiResponseWrapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface IBusReservationController {

    @PostMapping(EndpointConstants.ROUTES)
    ResponseEntity<ApiResponseWrapper<Map<String, Object>>> createRoute(
            @Valid @RequestBody CreateRouteRequestDto request);

    @PostMapping(EndpointConstants.BUSES)
    ResponseEntity<ApiResponseWrapper<Map<String, Object>>> createBus(
            @Valid @RequestBody CreateBusRequestDto request);

    @GetMapping(EndpointConstants.SEATS_AVAILABLE)
    ResponseEntity<ApiResponseWrapper<List<BusAvailabilityResponseDto>>> getAvailableSeats(
            @RequestParam("routeId") @Positive Long routeId,
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date);

    @PostMapping(EndpointConstants.RESERVATIONS)
    ResponseEntity<ApiResponseWrapper<ReservationResponseDto>> createReservation(
            @Valid @RequestBody CreateReservationRequestDto request);
}