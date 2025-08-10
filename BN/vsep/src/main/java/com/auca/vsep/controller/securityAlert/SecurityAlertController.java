package com.auca.vsep.controller.securityAlert;

import com.auca.vsep.core.securityAlert.model.SecurityAlert;
import com.auca.vsep.core.securityAlert.service.ISecurityAlertService;
import com.auca.vsep.core.util.securityAlert.EStatus;
import com.auca.vsep.core.util.securityAlert.EIssueType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@CrossOrigin(origins = "*")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/securityAlerts")
@Tag(name = "Security Alerts", description = "API for managing security alerts in the system")
public class SecurityAlertController {

    private final ISecurityAlertService alertService;

    @Operation(summary = "Create a new security alert",
            description = "Creates and returns the newly created security alert")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Alert created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/create")
    public ResponseEntity<SecurityAlert> createAlert(@RequestBody SecurityAlert alert) {
        SecurityAlert createdAlert = alertService.createAlert(alert);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdAlert.getId())
                .toUri();
        return ResponseEntity.created(location).body(createdAlert);
    }

    @Operation(summary = "Get all security alerts",
            description = "Returns a paginated list of all security alerts")
    @GetMapping
    public ResponseEntity<List<SecurityAlert>> getAllAlerts() {
        return ResponseEntity.ok(alertService.getAllAlerts());
    }

    @Operation(summary = "Get alert by ID",
            description = "Returns a single alert by its unique ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Alert found"),
            @ApiResponse(responseCode = "404", description = "Alert not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<SecurityAlert> getAlertById(
            @Parameter(description = "ID of the alert to be retrieved")
            @PathVariable UUID id) {
        return alertService.getAlertById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get alerts by user ID",
            description = "Returns all alerts associated with a specific user")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SecurityAlert>> getByUserId(
            @Parameter(description = "ID of the user")
            @PathVariable UUID userId) {
        return ResponseEntity.ok(alertService.getAlertsByUserId(userId));
    }

    @Operation(summary = "Update an existing alert",
            description = "Updates and returns the modified alert")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Alert updated successfully"),
            @ApiResponse(responseCode = "404", description = "Alert not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<SecurityAlert> updateAlert(
            @Parameter(description = "ID of the alert to be updated")
            @PathVariable UUID id,
            @RequestBody SecurityAlert alert) {
        return ResponseEntity.ok(alertService.updateAlert(id, alert));
    }

    @Operation(summary = "Delete an alert",
            description = "Deletes a security alert by its ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Alert deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Alert not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlert(
            @Parameter(description = "ID of the alert to be deleted")
            @PathVariable UUID id) {
        alertService.deleteAlert(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get alerts by status",
            description = "Returns all alerts with the specified status")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<SecurityAlert>> getAlertsByStatus(
            @Parameter(description = "Status to filter by")
            @PathVariable EStatus status) {
        return ResponseEntity.ok(alertService.getAlertsByStatus(status));
    }

    @Operation(summary = "Get alerts by issue type",
            description = "Returns all alerts with the specified issue type")
    @GetMapping("/issueType/{issueType}")
    public ResponseEntity<List<SecurityAlert>> getAlertsByIssueType(
            @Parameter(description = "Issue type to filter by")
            @PathVariable EIssueType issueType) {
        return ResponseEntity.ok(alertService.getAlertsByType(issueType));
    }



    @Operation(summary = "Get urgent alerts",
            description = "Returns a list of urgent alerts")
    @GetMapping("/urgent")
    public ResponseEntity<List<SecurityAlert>> getUrgentAlerts() {
        return ResponseEntity.ok(alertService.getUrgentAlerts());
    }

    @Operation(summary = "Resolve an alert",
            description = "Marks an alert as resolved with optional notes")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Alert resolved successfully"),
            @ApiResponse(responseCode = "404", description = "Alert not found")
    })
    @PatchMapping("/{id}/resolve")
    public ResponseEntity<SecurityAlert> resolveAlert(
            @Parameter(description = "ID of the alert to resolve")
            @PathVariable UUID id,
            @Parameter(description = "Resolution notes")
            @RequestParam(required = false) String resolutionNotes) {
        return ResponseEntity.ok(alertService.resolveAlert(id, resolutionNotes));
    }

    @Operation(summary = "Escalate an alert",
            description = "Marks an alert as urgent")
    @PatchMapping("/{id}/escalate")
    public ResponseEntity<SecurityAlert> escalateAlert(
            @Parameter(description = "ID of the alert to escalate")
            @PathVariable UUID id) {
        return ResponseEntity.ok(alertService.escalateAlert(id));
    }

    @Operation(summary = "Bulk retrieval of alerts",
            description = "Returns a list of alerts based on given alert IDs")
    @PostMapping("/bulk")
    public ResponseEntity<List<SecurityAlert>> getAlertsByIds(@RequestBody List<UUID> ids) {
        return ResponseEntity.ok(alertService.getAlertsByIds(ids));
    }

    @Operation(summary = "Soft delete an alert",
            description = "Marks an alert as deleted (soft delete) without permanently removing it from the system")
    @PatchMapping("/{id}/soft-delete")
    public ResponseEntity<SecurityAlert> softDeleteAlert(@PathVariable UUID id) {
        return ResponseEntity.ok(alertService.softDeleteAlert(id));
    }


    @Operation(summary = "Update alert response",
            description = "Updates the response and marks the alert as RESOLVED")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Response updated successfully"),
            @ApiResponse(responseCode = "404", description = "Alert not found"),
            @ApiResponse(responseCode = "400", description = "Invalid response")
    })
    @PatchMapping("/{id}/response")
    public ResponseEntity<SecurityAlert> updateAlertResponse(
            @Parameter(description = "ID of the alert to update") @PathVariable UUID id,
            @Parameter(description = "New response text") @RequestBody String response) {
        SecurityAlert updatedAlert = alertService.updateResponse(id, response);
        return ResponseEntity.ok(updatedAlert);
    }






}
