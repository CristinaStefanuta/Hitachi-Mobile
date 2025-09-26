package org.example.hitachimobile.repository;

import org.example.hitachimobile.model.SimDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SimDetailsRepository extends JpaRepository<SimDetails, Long> {
    Optional<SimDetails> findFirstByServiceNumberAndSimNumber(Long serviceNumber, Long simNumber);
}
