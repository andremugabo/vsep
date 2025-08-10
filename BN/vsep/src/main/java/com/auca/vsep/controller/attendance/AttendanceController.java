package com.auca.vsep.controller.attendance;

import com.auca.vsep.core.attendance.model.Attendance;
import com.auca.vsep.core.attendance.service.IAttendanceService;
import com.auca.vsep.core.util.attendance.EAttendanceStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;


@CrossOrigin(origins = "*")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/attendances")
@Tag(name = "Attendance", description = "Manage attendance records for events")
public class AttendanceController {

    private final IAttendanceService attendanceService;

    @Operation(
            summary = "Create an attendance record",
            description = "Creates a new attendance record for a given user and event with a specific status."
    )
    @PostMapping("/create")
    public Attendance createAttendance(
            @Parameter(description = "UUID of the user", required = true, in = ParameterIn.QUERY)
            @RequestParam UUID userId,

            @Parameter(description = "UUID of the event", required = true, in = ParameterIn.QUERY)
            @RequestParam UUID eventId,

            @Parameter(description = "Attendance status (e.g., PRESENT, ABSENT)", required = true, in = ParameterIn.QUERY)
            @RequestParam EAttendanceStatus status) {
        return attendanceService.createAttendance(userId, eventId, status);
    }

    @Operation(
            summary = "Get attendance records by event",
            description = "Returns a list of all attendance records for a specific event."
    )
    @GetMapping("/event/{eventId}")
    public List<Attendance> getAttendanceByEvent(
            @Parameter(description = "UUID of the event", required = true)
            @PathVariable UUID eventId) {
        return attendanceService.getAttendanceByEvent(eventId);
    }

    @Operation(
            summary = "Get attendance records by user",
            description = "Returns a list of attendance records associated with a specific user."
    )
    @GetMapping("/user/{userId}")
    public List<Attendance> getAttendanceByUser(
            @Parameter(description = "UUID of the user", required = true)
            @PathVariable UUID userId) {
        return attendanceService.getAttendanceByUser(userId);
    }

    @Operation(
            summary = "Update attendance status",
            description = "Updates the attendance status for a given attendance ID."
    )
    @PutMapping("/{attendanceId}/status")
    public ResponseEntity<Attendance> updateAttendanceStatus(
            @PathVariable UUID attendanceId,
            @RequestBody Map<String, String> requestBody) {

        String statusStr = requestBody.get("status");
        EAttendanceStatus status = EAttendanceStatus.valueOf(statusStr);

        Attendance updated = attendanceService.updateAttendanceStatus(attendanceId, status);
        return ResponseEntity.ok(updated);
    }


}
