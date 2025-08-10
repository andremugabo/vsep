package com.auca.vsep.controller.umugandaEvent;

import com.auca.vsep.core.attendance.model.Attendance;
import com.auca.vsep.core.attendance.service.IAttendanceService;
import com.auca.vsep.core.systemAlert.service.ISystemAlertService;
import com.auca.vsep.core.umugandaEvent.model.UmugandaEvent;
import com.auca.vsep.core.umugandaEvent.service.IUmugandaService;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.users.service.IUserService;
import com.auca.vsep.core.util.attendance.EAttendanceStatus;
import com.auca.vsep.core.util.systemAlert.ESystemAlertType;
import com.auca.vsep.core.util.systemAlert.SystemAlertTemplateService;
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
@RequestMapping("/api/umuganda")
@Tag(name = "Umuganda Events", description = "Operations related to Umuganda event management")
public class UmugandaEventController {

    private final IUmugandaService umugandaService;
    private final IUserService userService;
    private final ISystemAlertService systemAlertService;
    private final SystemAlertTemplateService systemAlertTemplateService;
    private final IAttendanceService attendanceService;

    @Operation(summary = "Create a new Umuganda event", description = "Creates a new Umuganda event and notifies all users by creating attendance records and system alerts.")
    @PostMapping("/create")
    public ResponseEntity<UmugandaEvent> createEvent(@RequestBody UmugandaEvent theEvent) {
        UmugandaEvent savedEvent = umugandaService.createUmuganda(theEvent);

        if (savedEvent != null) {
            List<User> allUsers = userService.getAllUsers();
            allUsers.forEach(user -> {
                Attendance attendance = new Attendance();
                attendance.setUser(user);
                attendance.setEvent(savedEvent);
                attendance.setStatus(EAttendanceStatus.ABSENT);
                attendanceService.createAttendance(attendance);

                String alertMessage = systemAlertTemplateService.getTemplateMessage(ESystemAlertType.UMUGANDA_EVENT_CREATED, user);
                systemAlertService.createSystemAlert(user, alertMessage, ESystemAlertType.UMUGANDA_EVENT_CREATED);
            });
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(savedEvent);
    }

    @Operation(summary = "Update an existing Umuganda event", description = "Updates the details of an existing Umuganda event by its ID.")
    @PutMapping("/update/{id}")
    public ResponseEntity<UmugandaEvent> updateEvent(@PathVariable UUID id, @RequestBody UmugandaEvent updatedEvent) {
        updatedEvent.setId(id);
        UmugandaEvent updated = umugandaService.updateUmuganda(updatedEvent);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @Operation(summary = "Delete an Umuganda event", description = "Marks the event as inactive instead of permanently deleting it.")
    @PutMapping("/delete/{id}")
    public ResponseEntity<String> deleteEvent(@PathVariable UUID id) {
        UmugandaEvent deleted = umugandaService.deleteUmuganda(id);
        if (deleted != null) {
            return ResponseEntity.ok("Umuganda event deleted successfully.");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Event not found.");
    }


    @Operation(summary = "Get all Umuganda events", description = "Returns a list of all Umuganda events.")
    @GetMapping
    public ResponseEntity<List<UmugandaEvent>> getAllEvents() {
        List<UmugandaEvent> events = umugandaService.getAllUmugandaEvent();
        return ResponseEntity.ok(events);
    }
}
