package com.example.pos.constant;

/** Centralized application response and error messages. */
public final class MessageConstants {
    private MessageConstants() {
    }

    public static final String APPLICATION_NAME = "POS Examination Starter";
    public static final String APPLICATION_RUNNING = "The Spring Boot application is running.";
    public static final String TESTS_RETRIEVED_SUCCESSFULLY = "Tests retrieved successfully";
    public static final String TESTS_SEARCHED_SUCCESSFULLY = "Tests searched successfully";
    public static final String TEST_RETRIEVED_SUCCESSFULLY = "Test retrieved successfully";
    public static final String TEST_CREATED_SUCCESSFULLY = "Test created successfully";
    public static final String TEST_UPDATED_SUCCESSFULLY = "Test updated successfully";
    public static final String TEST_DELETED_SUCCESSFULLY = "Test deleted successfully";
    public static final String TEST_NOT_FOUND = "Test not found";
    public static final String UNABLE_TO_RETRIEVE_TESTS = "Unable to retrieve tests";
    public static final String UNABLE_TO_RETRIEVE_TEST = "Unable to retrieve test";
    public static final String UNABLE_TO_CREATE_TEST = "Unable to create test";
    public static final String UNABLE_TO_UPDATE_TEST = "Unable to update test";
    public static final String UNABLE_TO_DELETE_TEST = "Unable to delete test";
    public static final String UNEXPECTED_ERROR = "An unexpected error occurred";
    public static final String REQUEST_VALIDATION_FAILED = "Request validation failed";
    public static final String ENDPOINT_NOT_FOUND = "Requested endpoint was not found";


    public static final String ROUTE_CREATED = "Route created successfully";
    public static final String BUS_CREATED = "Bus created successfully";
    public static final String AVAILABLE_SEATS_FETCHED = "Available seats retrieved successfully";
    public static final String RESERVATION_CREATED = "Reservation hold created successfully";

    public static final String DUPLICATE_ROUTE_CODE = "Route code already exists";
    public static final String DUPLICATE_REGISTRATION = "Bus registration number already exists";
    public static final String ROUTE_NOT_FOUND = "Route not found";
    public static final String ROUTE_INACTIVE = "Route is inactive";
    public static final String CAPACITY_NOT_FOUND = "Seat capacity layout not found";
    public static final String BUS_NOT_FOUND = "Bus not found";
    public static final String BUS_INACTIVE = "Bus is inactive";
    public static final String INVALID_DATE = "Travel date must not be in the past";
    public static final String DEPARTURE_WINDOW_INVALID = "Bus departure must be at least 10 minutes away";
    public static final String SAME_ORIGIN_DESTINATION = "Origin and destination must differ";
    public static final String INVALID_SEAT_NUMBER = "Seat number is invalid for the selected bus layout";
    public static final String DUPLICATE_SEAT_IN_REQUEST = "Duplicate seat numbers are not allowed";
    public static final String SEAT_UNAVAILABLE = "One or more requested seats are unavailable";
    public static final String INVALID_MOBILE = "Invalid Sri Lankan mobile number";
    public static final String INVALID_EMAIL = "Invalid email address";


}
