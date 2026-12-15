package com.quiverly.backend.service;

import com.quiverly.backend.model.Session;
import com.quiverly.backend.model.SurfSpot;
import com.quiverly.backend.model.Surfboard;
import com.quiverly.backend.repository.SessionRepository;
import com.quiverly.backend.repository.SurfSpotRepository;
import com.quiverly.backend.repository.SurfboardRepository;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final SurfSpotRepository surfSpotRepository;
    private final SurfboardRepository surfboardRepository;

    public SessionService(
        SessionRepository sessionRepository,
        SurfSpotRepository surfSpotRepository,
        SurfboardRepository surfboardRepository
    ) {
        this.sessionRepository = sessionRepository;
        this.surfSpotRepository = surfSpotRepository;
        this.surfboardRepository = surfboardRepository;
    }

    public List<Session> getSessionsByUser(Long userId) {
        return sessionRepository.findAllByUserIdOrderBySessionDateDescStartTimeDesc(
            userId
        );
    }

    public Session addSession(Session session) {
        return sessionRepository.save(session);
    }

    public void deleteSession(Long sessionId, String username) {
        Session session = sessionRepository
            .findById(sessionId)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Session not found with id: " + sessionId
                )
            );
        checkOwnership(session, username);
        sessionRepository.delete(session);
    }

    @Transactional
    public Session updateSession(
        Long sessionId,
        Long spotId,
        Long surfboardId,
        LocalDate sessionDate,
        LocalTime startTime,
        LocalTime endTime,
        Boolean fun,
        String notes,
        Integer rating,
        String username
    ) {
        Session session = sessionRepository
            .findById(sessionId)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Session not found with id: " + sessionId
                )
            );
        checkOwnership(session, username);

        if (spotId != null) {
            SurfSpot spot = surfSpotRepository
                .findById(spotId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Spot not found with id: " + spotId
                    )
                );
            if (!spot.getUser().getUsername().equals(username)) {
                throw new AccessDeniedException(
                    "You do not have permissoin to edit this spot"
                );
            }
            session.setSpot(spot);
        }

        if (surfboardId != null) {
            Surfboard surfboard = surfboardRepository
                .findById(surfboardId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Surfboard not found with id: " + surfboardId
                    )
                );
            if (!surfboard.getOwner().getUsername().equals(username)) {
                throw new AccessDeniedException(
                    "You do not have permission to use this board"
                );
            }
            session.setSurfboard(surfboard);
        }

        if (sessionDate != null) session.setSessionDate(sessionDate);
        if (startTime != null) session.setStartTime(startTime);
        if (endTime != null) session.setEndTime(endTime);
        if (fun != null) session.setFun(fun);
        if (notes != null) session.setNotes(notes);
        if (rating != null) session.setRating(rating);
        return sessionRepository.save(session);
    }

    private void checkOwnership(Session session, String username) {
        if (!session.getUser().getUsername().equals(username)) {
            throw new AccessDeniedException(
                "You do not have permission to modify this session (¬_¬)"
            );
        }
    }
}
