package com.quiverly.backend.service;

import com.quiverly.backend.model.SurfSpot;
import com.quiverly.backend.repository.SurfSpotRepository;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
public class SurfSpotService {

    private final SurfSpotRepository surfSpotRepository;

    public SurfSpotService(SurfSpotRepository surfSpotRepository) {
        this.surfSpotRepository = surfSpotRepository;
    }

    public List<SurfSpot> getSurfSpotByUser(Long userId) {
        return surfSpotRepository.findAllByUserId(userId);
    }

    public SurfSpot addSpot(SurfSpot surfSpot) {
        return surfSpotRepository.save(surfSpot);
    }

    public void deleteSpot(Long surfSpotId, String username) {
        SurfSpot surfSpot = surfSpotRepository
            .findById(surfSpotId)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "SurfSpot not found with id: " + surfSpotId
                )
            );
        checkOwnership(surfSpot, username);
        surfSpotRepository.delete(surfSpot);
    }

    @Transactional
    public SurfSpot updateSpot(
        Long surfSpotId,
        String name,
        String country,
        BigDecimal latitude,
        BigDecimal longitude,
        String username
    ) {
        SurfSpot surfSpot = surfSpotRepository
            .findById(surfSpotId)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "SurfSpot not found with id: " + surfSpotId
                )
            );
        checkOwnership(surfSpot, username);
        if (name != null && !name.isEmpty()) surfSpot.setName(name);
        if (country != null && !country.isEmpty()) surfSpot.setCountry(country);
        if (latitude != null) surfSpot.setLatitude(latitude);
        if (longitude != null) surfSpot.setLongitude(longitude);

        return surfSpotRepository.save(surfSpot);
    }

    // make sure that they are accessing their own spot
    private void checkOwnership(SurfSpot surfSpot, String username) {
        if (!surfSpot.getUser().getUsername().equals(username)) {
            throw new AccessDeniedException(
                "You do not have permission to modify this spot (¬_¬)"
            );
        }
    }
}
