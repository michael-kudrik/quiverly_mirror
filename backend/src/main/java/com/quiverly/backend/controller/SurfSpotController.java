package com.quiverly.backend.controller;

import com.quiverly.backend.dto.SurfSpotUpdateRequest;
import com.quiverly.backend.model.SurfSpot;
import com.quiverly.backend.model.User;
import com.quiverly.backend.service.SurfSpotService;
import com.quiverly.backend.service.UserService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/v1/surfspot")
public class SurfSpotController {

    private final SurfSpotService surfSpotService;
    private final UserService userService;

    @Autowired
    public SurfSpotController(
        SurfSpotService surfSpotService,
        UserService userService
    ) {
        this.surfSpotService = surfSpotService;
        this.userService = userService;
    }

    @GetMapping(path = "my-spots")
    public List<SurfSpot> getSurfSpotByUser(Principal principal) {
        User user = userService.getUserByUsername(principal.getName());
        return surfSpotService.getSurfSpotByUser(user.getId());
    }

    @PostMapping
    public SurfSpot addSurfSpot(
        @Valid @RequestBody SurfSpot surfSpot,
        Principal principal
    ) {
        User user = userService.getUserByUsername(principal.getName());
        surfSpot.setUser(user);
        return surfSpotService.addSpot(surfSpot);
    }

    @DeleteMapping(path = "{surfSpotId}")
    public void deleteSurfSpot(
        @PathVariable Long surfSpotId,
        Principal principal
    ) {
        surfSpotService.deleteSpot(surfSpotId, principal.getName());
    }

    @PatchMapping(path = "{surfSpotId}")
    public SurfSpot updateSurfSpot(
        @PathVariable Long surfSpotId,
        @Valid @RequestBody SurfSpotUpdateRequest request,
        Principal principal
    ) {
        return surfSpotService.updateSpot(
            surfSpotId,
            request.getName(),
            request.getCountry(),
            request.getLatitude(),
            request.getLongitude(),
            principal.getName()
        );
    }
}
