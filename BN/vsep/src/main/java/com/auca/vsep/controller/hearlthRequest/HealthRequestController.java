package com.auca.vsep.controller.hearlthRequest;

import com.auca.vsep.core.hearlthRequest.model.HealthRequest;
import com.auca.vsep.core.hearlthRequest.service.IHealthRequestService;
import com.auca.vsep.core.util.healthRequest.EHealthRequestStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@CrossOrigin(origins = "*")
@RestController // Changed from @Controller to enable proper REST response handling
@RequiredArgsConstructor
@RequestMapping("/api/health-requests")
@Tag(name = "Health Requests", description = "Manage health-related user requests")
public class HealthRequestController {

    private final IHealthRequestService healthRequestService;

    @Operation(summary = "Create a new health request", description = "Submits a new health request and returns the created entity.")
    @PostMapping
    public ResponseEntity<HealthRequest> createRequest(@RequestBody HealthRequest request) throws ChangeSetPersister.NotFoundException {
        HealthRequest saved = healthRequestService.createHealthRequest(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(summary = "Get all health requests", description = "Returns a list of all submitted health requests.")
    @GetMapping
    public ResponseEntity<List<HealthRequest>> getAllRequests() {
        return ResponseEntity.ok(healthRequestService.getAllHealthRequests());
    }

    @Operation(summary = "Get a health request by ID", description = "Returns a health request by its UUID.")
    @GetMapping("/{id}")
    public ResponseEntity<HealthRequest> getRequestById(@PathVariable UUID id) {
        return healthRequestService.getHealthRequestById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get health requests by user ID", description = "Returns a list of health requests submitted by a specific user.")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<HealthRequest>> getByUserId(@PathVariable UUID userId) {
        return ResponseEntity.ok(healthRequestService.getHealthRequestsByUserId(userId));
    }

    @Operation(summary = "Get health requests by status", description = "Returns health requests filtered by status (e.g., PENDING, APPROVED).")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<HealthRequest>> getByStatus(@PathVariable EHealthRequestStatus status) {
        return ResponseEntity.ok(healthRequestService.getHealthRequestsByStatus(status));
    }

    @Operation(summary = "Update a health request", description = "Updates an existing health request by ID.")
    @PutMapping("/{id}")
    public ResponseEntity<HealthRequest> updateRequest(@PathVariable UUID id, @RequestBody HealthRequest request) {
        try {
            return ResponseEntity.ok(healthRequestService.updateHealthRequest(id, request));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete a health request", description = "Deletes a health request by ID.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable UUID id) {
        try {
            healthRequestService.deleteHealthRequest(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Update resolution notes", description = "Updates only the resolution notes of a health request.")
    @PatchMapping("/{id}/resolution-notes")
    public ResponseEntity<HealthRequest> updateResolutionNotes(
            @PathVariable UUID id,
            @RequestBody String resolutionNotes
    ) {
        try {
            HealthRequest updatedRequest = healthRequestService.updateResolutionNotes(id, resolutionNotes);
            return ResponseEntity.ok(updatedRequest);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

}
