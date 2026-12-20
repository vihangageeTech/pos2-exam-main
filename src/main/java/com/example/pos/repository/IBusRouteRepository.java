package com.example.pos.repository;

import com.example.pos.entity.busRoute.BusRoute;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IBusRouteRepository extends JpaRepository<BusRoute, Long> {

    boolean existsByRouteCodeIgnoreCase(String routeCode);

    Optional<BusRoute> findByRouteCodeIgnoreCase(String routeCode);
}