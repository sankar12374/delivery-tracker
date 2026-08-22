package com.lastmile.deliverytracker.repository;

import com.lastmile.deliverytracker.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AreaRepository extends JpaRepository<Area, Long> {

    Optional<Area> findByName(String name);

    List<Area> findByZoneId(Long zoneId);

    boolean existsByName(String name);
}