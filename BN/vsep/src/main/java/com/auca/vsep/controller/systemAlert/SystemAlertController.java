package com.auca.vsep.controller.systemAlert;

import com.auca.vsep.core.systemAlert.model.SystemAlert;
import com.auca.vsep.core.systemAlert.service.ISystemAlertService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*")
@RestController
@RequiredArgsConstructor
@RequestMapping("api/systemAlert")
@Tag(name = "System Alerts", description = "Endpoints for retrieving system alerts")
public class SystemAlertController {

    private final ISystemAlertService systemAlertService;

    @Operation(summary = "Get all system alerts", description = "Returns a list of all system alerts in the system.")
    @GetMapping("/allAlert")
    public ResponseEntity<List<SystemAlert>> getAllAlert() {
        List<SystemAlert> getAlert = systemAlertService.getAllAlert();
        return ResponseEntity.status(HttpStatus.OK).body(getAlert);
    }

    @Operation(summary = "Get alerts by user ID", description = "Returns a list of system alerts for a specific user.")
    @GetMapping("/alert/{id}")
    public ResponseEntity<List<SystemAlert>> getAlertByUser(@PathVariable("id") UUID id) {
        List<SystemAlert> getByUser = systemAlertService.findByUser(id);
        return ResponseEntity.ok(getByUser);
    }
}
