package com.example.pos.constant;

public class EndpointConstants {

    public static final String V1 = "/api/v1";
    public static final String TEST = "/test";

    public static final String API_V1 = "/api/v1";

    public static final String ROUTES = API_V1 + "/routes" ;


    public static final String BUSES = API_V1 + "/buses";


    public static final String SEATS_AVAILABLE = API_V1 + "/seats/available";

    public static final String RESERVATIONS = API_V1 + "/reservations";

    public static final String CONFIRM_RESERVATION = RESERVATIONS + "/{reservationId}/confirm";

}
