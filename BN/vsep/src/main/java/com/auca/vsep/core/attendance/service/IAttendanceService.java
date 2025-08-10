package com.auca.vsep.core.attendance.service;

import com.auca.vsep.core.attendance.model.Attendance;
import com.auca.vsep.core.util.attendance.EAttendanceStatus;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface IAttendanceService {

    Attendance createAttendance(Attendance attendance);
    Attendance createAttendance(UUID userId, UUID eventId, EAttendanceStatus status);
    List<Attendance> getAttendanceByEvent(UUID eventId);
    List<Attendance> getAttendanceByUser(UUID userId);
    Attendance updateAttendanceStatus(UUID attendanceId, EAttendanceStatus status);

}
