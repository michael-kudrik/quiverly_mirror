package com.quiverly.backend.controller;

import com.quiverly.backend.dto.SessionUpdateRequest;
import com.quiverly.backend.model.Session;
import com.quiverly.backend.model.User;
import com.quiverly.backend.service.SessionService;
import com.quiverly.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/session")
public class SessionController {
    private final SessionService sessionService;
    private final UserService userService;

    @Autowired
    public SessionController(SessionService sessionService, UserService userService) {
        this.sessionService = sessionService;
        this.userService = userService;

    }

    @GetMapping(path = "my-sessions")
    public List<Session> getSessionByUser(Principal principal) {
        User user = userService.getUserByUsername(principal.getName());
        return sessionService.getSessionsByUser(user.getId());
    }

    @PostMapping
    public Session addSession(@Valid @RequestBody Session session, Principal principal) {
        User user = userService.getUserByUsername(principal.getName());
        session.setUser(user);
        return sessionService.addSession(session);
    }

    @DeleteMapping(path = "{sessionId}")
    public void deleteSession(@PathVariable Long sessionId, Principal principal) {
        sessionService.deleteSession(sessionId, principal.getName());
    }

    @PatchMapping(path = "{sessionId}")
    public Session updateSession(@PathVariable Long sessionId, @Valid @RequestBody SessionUpdateRequest request, Principal principal) {
        return sessionService.updateSession(
                sessionId, request.getSpotId(), request.getSurfboardId(), request.getSessionDate(), request.getStartTime(), request.getEndTime(), request.getFun(), request.getNotes(), request.getRating(), principal.getName());


    }
}
