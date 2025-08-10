package com.auca.vsep.core.hearlthRequest.service;


import com.auca.vsep.core.hearlthRequest.model.HealthRequest;
import com.auca.vsep.core.hearlthRequest.repository.IHearlthRequestRepository;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.users.repository.IUsersRepository;
import com.auca.vsep.core.util.healthRequest.EHealthRequestStatus;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HealthserviceImpl implements IHealthRequestService{


    private final IHearlthRequestRepository healthRequestRepository;
    private final IUsersRepository usersRepository;




    @Override
    public HealthRequest createHealthRequest(HealthRequest healthRequest) throws ChangeSetPersister.NotFoundException {
        UUID userId = healthRequest.getUser().getId();
        User user = usersRepository.findById(userId).orElseThrow(ChangeSetPersister.NotFoundException::new);
        healthRequest.setUser(user);
        return healthRequestRepository.save(healthRequest);
    }



    @Override
    public List<HealthRequest> getAllHealthRequests() {
        return healthRequestRepository.findAll();
    }

    @Override
    public List<HealthRequest> getHealthRequestsByUserId(UUID userId) {
        return healthRequestRepository.findByUser_Id(userId);
    }

    @Override
    public Optional<HealthRequest> getHealthRequestById(UUID id) {
        return healthRequestRepository.findById(id);
    }

    @Override
    public List<HealthRequest> getHealthRequestsByStatus(EHealthRequestStatus status) {
        return healthRequestRepository.findByStatus(status);
    }

    @Override
    public HealthRequest updateHealthRequest(UUID id, HealthRequest updatedRequest) {
        HealthRequest existing = healthRequestRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("HealthRequest not found"));

        existing.setDescription(updatedRequest.getDescription());
        existing.setStatus(updatedRequest.getStatus());
        existing.setResolutionNotes(updatedRequest.getResolutionNotes());

        return healthRequestRepository.save(existing);
    }

    @Override
    public void deleteHealthRequest(UUID id) {
        if (!healthRequestRepository.existsById(id)) {
            throw new EntityNotFoundException("HealthRequest not found");
        }
        HealthRequest theHealth = new HealthRequest();
        theHealth.setActive(Boolean.FALSE);
        healthRequestRepository.save(theHealth);
    }

    @Override
    public HealthRequest updateResolutionNotes(UUID id, String resolutionNotes) {
        HealthRequest request = healthRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Health request not found"));

        request.setResolutionNotes(resolutionNotes);
        request.setStatus(EHealthRequestStatus.COMPLETED);
        return healthRequestRepository.save(request);
    }



}
