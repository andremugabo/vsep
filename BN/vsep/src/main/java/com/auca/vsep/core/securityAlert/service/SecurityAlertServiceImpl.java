package com.auca.vsep.core.securityAlert.service;

import com.auca.vsep.core.securityAlert.model.SecurityAlert;
import com.auca.vsep.core.securityAlert.repository.ISecurityAlertRepository;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.users.repository.IUsersRepository;
import com.auca.vsep.core.util.securityAlert.EIssueType;
import com.auca.vsep.core.util.securityAlert.EStatus;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SecurityAlertServiceImpl implements ISecurityAlertService {

    private final ISecurityAlertRepository alertRepository;
    private final IUsersRepository usersRepository;

    @Override
    public SecurityAlert createAlert(SecurityAlert alert) {
        // Dynamically set issue type if not provided
        if (alert.getType() == null && alert.getDescription() != null) {
            String desc = alert.getDescription().toLowerCase();

            if (desc.contains("noise")) {
                alert.setType(EIssueType.NOISE_DISTURBANCE);
            } else if (desc.contains("theft") || desc.contains("stolen")) {
                alert.setType(EIssueType.THEFT_REPORT);
            } else if (desc.contains("fire") || desc.contains("smoke")) {
                alert.setType(EIssueType.FIRE_RISK);
            } else if (desc.contains("vandalism") || desc.contains("damage to property")) {
                alert.setType(EIssueType.VANDALISM);
            } else if (desc.contains("suspicious")) {
                alert.setType(EIssueType.SUSPICIOUS_ACTIVITY);
            } else if (desc.contains("assault") || desc.contains("attack")) {
                alert.setType(EIssueType.ASSAULT);
            } else if (desc.contains("missing")) {
                alert.setType(EIssueType.MISSING_PERSON);
            } else if (desc.contains("traffic")) {
                alert.setType(EIssueType.TRAFFIC_VIOLATION);
            } else if (desc.contains("accident")) {
                alert.setType(EIssueType.VEHICLE_ACCIDENT);
            } else if (desc.contains("drug")) {
                alert.setType(EIssueType.DRUG_ACTIVITY);
            } else if (desc.contains("armed") || desc.contains("intrusion") || desc.contains("gun")) {
                alert.setType(EIssueType.ARMED_INTRUSION);
            } else if (desc.contains("harassment")) {
                alert.setType(EIssueType.HARASSMENT);
            } else if (desc.contains("crowd") || desc.contains("control")) {
                alert.setType(EIssueType.CROWD_CONTROL_ISSUE);
            } else {
                // Default issue type if no keyword matches
                alert.setType(EIssueType.SUSPICIOUS_ACTIVITY);
            }
        }

        // Set default status if not provided
        if (alert.getStatus() == null) {
            alert.setStatus(EStatus.PENDING);
        }

        // Auto-set urgent status for critical issues
        if (alert.getType() == EIssueType.ARMED_INTRUSION || alert.getType() == EIssueType.FIRE_RISK) {
            alert.setStatus(EStatus.URGENT);
        }

        // Set creation timestamp
        alert.setCreatedAt(LocalDateTime.now());

        return alertRepository.save(alert);
    }


    @Override
    @Transactional(readOnly = true)
    public List<SecurityAlert> getAllAlerts() {
        return alertRepository.findAllByActiveTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SecurityAlert> getAlertById(UUID id) {
        return alertRepository.findByIdAndActiveTrue(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SecurityAlert> getAlertsByUserId(UUID userId) {
        return alertRepository.findByUserIdAndActiveTrue(userId);
    }

    @Override
    public SecurityAlert updateAlert(UUID id, SecurityAlert alert) {
        SecurityAlert existing = alertRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new EntityNotFoundException("SecurityAlert with id " + id + " not found"));

        // Only update mutable fields
        existing.setDescription(alert.getDescription());
        existing.setLocation(alert.getLocation());
        existing.setType(alert.getType());
        existing.setStatus(alert.getStatus());
        existing.setUpdatedAt(LocalDateTime.now());

        return alertRepository.save(existing);
    }

    @Override
    public void deleteAlert(UUID id) {
        SecurityAlert alert = alertRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("SecurityAlert with id " + id + " not found"));

        // Soft delete instead of physical delete
        alert.setActive(false);
        alertRepository.save(alert);
    }

    @Override
    public List<SecurityAlert> getAlertsByStatus(EStatus status) {
        return alertRepository.findByStatusAndActiveTrue(status);
    }

    @Override
    public List<SecurityAlert> getAlertsByType(EIssueType type) {
        return alertRepository.findByTypeAndActiveTrue(type);
    }



    @Override
    public List<SecurityAlert> getUrgentAlerts() {
        return alertRepository.findByStatusAndActiveTrue(EStatus.URGENT);
        // Assuming you want to return urgent alerts here
    }

    @Override
    public SecurityAlert resolveAlert(UUID id, String resolutionNotes) {
        SecurityAlert alert = alertRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new EntityNotFoundException("SecurityAlert not found"));

        alert.setStatus(EStatus.RESOLVED);
        return alertRepository.save(alert);
    }

    @Override
    public SecurityAlert assignAlertToStaff(UUID alertId, UUID staffId) {
        SecurityAlert alert = alertRepository.findById(alertId)
                .orElseThrow(() -> new IllegalArgumentException("Alert not found"));

        User staff = usersRepository.findById(staffId)
                .orElseThrow(() -> new IllegalArgumentException("Staff member not found"));

        alert.setUser(staff);
        return alertRepository.save(alert);
    }

    @Override
    public long countAlertsByStatus() {
        return alertRepository.count();
    }



    @Override
    public List<SecurityAlert> getAlertsByIds(List<UUID> ids) {
        return alertRepository.findAllById(ids);
    }

    @Override
    public SecurityAlert softDeleteAlert(UUID id) {
        SecurityAlert alert = alertRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Alert not found"));

        // Set the alert's "deleted" flag to true (assuming there is such a field)
        alert.setActive(false);  // You should have a `setDeleted()` method in your entity
        return alertRepository.save(alert);
    }


    @Override
    public SecurityAlert escalateAlert(UUID id) {
        SecurityAlert alert = alertRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new EntityNotFoundException("SecurityAlert not found"));

        alert.setStatus(EStatus.URGENT);
        alert.setUpdatedAt(LocalDateTime.now());

        return alertRepository.save(alert);
    }

    @Override
    public SecurityAlert updateResponse(UUID id, String response) {
        if (response == null || response.trim().isEmpty()) {
            throw new IllegalArgumentException("Response cannot be null or empty");
        }

        SecurityAlert alert = alertRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new EntityNotFoundException("SecurityAlert with id " + id + " not found"));

        alert.setResponse(response);
        alert.setStatus(EStatus.RESOLVED);
        alert.setUpdatedAt(LocalDateTime.now());

        return alertRepository.save(alert);
    }



}
