package com.auca.vsep.core.hearlthRequest.service;

import com.auca.vsep.core.hearlthRequest.model.HealthRequest;
import com.auca.vsep.core.util.healthRequest.EHealthRequestStatus;
import org.springframework.data.crossstore.ChangeSetPersister;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IHealthRequestService {
    HealthRequest createHealthRequest(HealthRequest request) throws ChangeSetPersister.NotFoundException;
    List<HealthRequest> getAllHealthRequests();
    List<HealthRequest> getHealthRequestsByUserId(UUID userId);
    Optional<HealthRequest> getHealthRequestById(UUID id);
    List<HealthRequest> getHealthRequestsByStatus(EHealthRequestStatus status);
    HealthRequest updateHealthRequest(UUID id, HealthRequest request);
    void deleteHealthRequest(UUID id);
    HealthRequest updateResolutionNotes(UUID id, String resolutionNotes);

}
