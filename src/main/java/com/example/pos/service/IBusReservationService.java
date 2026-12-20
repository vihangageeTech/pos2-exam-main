package com.example.pos.service;

import com.example.pos.dto.*;
import com.example.pos.network.ResponseData;
import com.example.pos.network.ResponseDataPack;

import java.time.LocalDate;
import java.util.Map;

public interface IBusReservationService {

    ResponseData<Map<String, Object>> createRoute(CreateRouteRequestDto request);

    ResponseData<Map<String, Object>> createBus(CreateBusRequestDto request);

    ResponseDataPack<BusAvailabilityResponseDto> getAvailableSeats(
            Long routeId, LocalDate date);

    ResponseData<ReservationResponseDto> createReservation(
            CreateReservationRequestDto request);
}