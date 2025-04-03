package uk.ac.rhul.teamproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.rhul.teamproject.model.Alert;

import java.util.UUID;

/**
 * Repository for Alert entities.
 */
@Repository
public interface AlertRepository extends JpaRepository<Alert, UUID> {
} 