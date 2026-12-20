package com.example.pos.repository;

import com.example.pos.entity.Bus.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IBusRepository extends JpaRepository<Bus, Long> {

    boolean existsByRegistrationNumberIgnoreCase(String registrationNumber);

    Optional<Bus> findByRegistrationNumberIgnoreCase(String registrationNumber);

    @Query(value = "SELECT * FROM buses "
            + "WHERE route_id = :routeId "
            + "AND active = true", nativeQuery = true)
    List<Bus> findByRoute_IdAndActiveTrue(
            @Param("routeId") Long routeId
    );

    @Query(value = "SELECT * FROM buses "
            + "WHERE bus_id = :busId "
            + "FOR UPDATE", nativeQuery = true)
    Optional<Bus> findBusForUpdate(
            @Param("busId") Long busId
    );
}