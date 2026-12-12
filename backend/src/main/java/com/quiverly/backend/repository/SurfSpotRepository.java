package com.quiverly.backend.repository;

import com.quiverly.backend.model.SurfSpot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SurfSpotRepository extends JpaRepository<SurfSpot, Long> {

    List<SurfSpot> findAllByUserId(Long userId);
}
