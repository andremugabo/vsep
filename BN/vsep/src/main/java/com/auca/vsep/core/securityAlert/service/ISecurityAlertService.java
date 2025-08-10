package com.auca.vsep.core.securityAlert.service;

import com.auca.vsep.core.securityAlert.model.SecurityAlert;
import com.auca.vsep.core.util.securityAlert.EIssueType;
import com.auca.vsep.core.util.securityAlert.EStatus;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ISecurityAlertService {

    // Core CRUD Operations
    SecurityAlert createAlert(SecurityAlert alert);
    Optional<SecurityAlert> getAlertById(UUID id);
    List<SecurityAlert> getAllAlerts();
    SecurityAlert updateAlert(UUID id, SecurityAlert alert);
    void deleteAlert(UUID id);

    // Enhanced Query Methods
    List<SecurityAlert> getAlertsByUserId(UUID userId);
    List<SecurityAlert> getAlertsByStatus(EStatus status);
    List<SecurityAlert> getAlertsByType(EIssueType type);
    List<SecurityAlert> getUrgentAlerts();

    // Business Logic Methods
    SecurityAlert escalateAlert(UUID id);
    SecurityAlert resolveAlert(UUID id, String resolutionNotes);
    SecurityAlert assignAlertToStaff(UUID alertId, UUID staffId);

    // Utility Methods
    long countAlertsByStatus();

    List<SecurityAlert> getAlertsByIds(List<UUID> ids);

    SecurityAlert softDeleteAlert(UUID id);
    SecurityAlert updateResponse(UUID id, String response);

}