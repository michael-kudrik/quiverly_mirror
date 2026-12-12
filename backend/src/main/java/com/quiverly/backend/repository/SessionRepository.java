package com.quiverly.backend.repository;

import com.quiverly.backend.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {
    // holy yap! Spring Data JPA allows us to do below
    List<Session> findAllByUserIdOrderBySessionDateDescStartTimeDesc(Long userId);
}
