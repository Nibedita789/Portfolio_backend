package com.nibedita.vida.repository;

import com.nibedita.vida.entity.AccessRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AccessRequestRepository extends JpaRepository<AccessRequest, Long> {

    List<AccessRequest> findByStatus(String status);

    Optional<AccessRequest> findFirstByVisitor_IdAndStatusOrderByExpiresAtDesc(
        Long visitorId, String status
    );
}
