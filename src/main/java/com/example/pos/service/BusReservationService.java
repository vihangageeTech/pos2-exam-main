package com.example.pos.service;

import com.example.pos.dto.*;
import com.example.pos.network.ResponseData;
import com.example.pos.network.ResponseDataPack;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

import static com.example.pos.constant.MessageConstants.*;

@Service
@RequiredArgsConstructor
public class BusReservationService implements IBusReservationService {

    private final BusReservationServiceImpl serviceImpl;

    @Override
    public ResponseData<Map<String, Object>> createRoute(
            CreateRouteRequestDto request) {

        try {
            return serviceImpl.createRoute(request);
        } catch (DataIntegrityViolationException exception) {
            return ResponseData.error(HttpStatus.CONFLICT, DUPLICATE_ROUTE_CODE);
        }
    }

    @Override
    public ResponseData<Map<String, Object>> createBus(
            CreateBusRequestDto request) {

        try {
            return serviceImpl.createBus(request);
        } catch (DataIntegrityViolationException exception) {
            return ResponseData.error(HttpStatus.CONFLICT, DUPLICATE_REGISTRATION);
        }
    }

    @Override
    public ResponseDataPack<BusAvailabilityResponseDto> getAvailableSeats(
            Long routeId, LocalDate date) {

        return serviceImpl.getAvailableSeats(routeId, date);
    }

    @Override
    public ResponseData<ReservationResponseDto> createReservation(
            CreateReservationRequestDto request) {

        return serviceImpl.createReservation(request);
    }
}