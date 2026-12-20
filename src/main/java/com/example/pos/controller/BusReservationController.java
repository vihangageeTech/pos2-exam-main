package com.example.pos.controller;

import com.example.pos.dto.*;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.IBusReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class BusReservationController implements IBusReservationController {

    private final IBusReservationService service;

    @Override
    public ResponseEntity<ApiResponseWrapper<Map<String, Object>>> createRoute(
            CreateRouteRequestDto request) {

        return NetworkUtils.wrap(service.createRoute(request));
    }

    @Override
    public ResponseEntity<ApiResponseWrapper<Map<String, Object>>> createBus(
            CreateBusRequestDto request) {

        return NetworkUtils.wrap(service.createBus(request));
    }

    @Override
    public ResponseEntity<ApiResponseWrapper<List<BusAvailabilityResponseDto>>> getAvailableSeats(
            Long routeId, LocalDate date) {

        return NetworkUtils.wrap(service.getAvailableSeats(routeId, date));
    }

    @Override
    public ResponseEntity<ApiResponseWrapper<ReservationResponseDto>> createReservation(
            CreateReservationRequestDto request) {

        return NetworkUtils.wrap(service.createReservation(request));
    }
}