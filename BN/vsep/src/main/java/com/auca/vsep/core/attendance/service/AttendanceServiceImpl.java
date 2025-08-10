package com.auca.vsep.core.attendance.service;

import com.auca.vsep.core.attendance.model.Attendance;
import com.auca.vsep.core.attendance.repository.IAttendanceRepository;
import com.auca.vsep.core.umugandaEvent.model.UmugandaEvent;
import com.auca.vsep.core.umugandaEvent.repository.IUmugandaEventRepository;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.users.repository.IUsersRepository;
import com.auca.vsep.core.util.attendance.EAttendanceStatus;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements IAttendanceService {

    private final IAttendanceRepository attendanceRepository;
    private final IUsersRepository usersRepository;
    private final IUmugandaEventRepository umugandaEventRepository;

    @Override
    public Attendance createAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @Override
    public Attendance createAttendance(UUID userId, UUID eventId, EAttendanceStatus status) {
        User user = usersRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with ID " + userId));

        UmugandaEvent event = umugandaEventRepository.findById(eventId)
                .orElseThrow(() -> new EntityNotFoundException("Event not found with ID " + eventId));

        Attendance attendance = new Attendance();
        attendance.setUser(user);
        attendance.setEvent(event);
        attendance.setStatus(status);

        return attendanceRepository.save(attendance);
    }

    @Override
    public List<Attendance> getAttendanceByEvent(UUID eventId) {
        return attendanceRepository.findByEventId(eventId);
    }

    @Override
    public List<Attendance> getAttendanceByUser(UUID userId) {
        return attendanceRepository.findByUserId(userId);
    }

    @Override
    public Attendance updateAttendanceStatus(UUID attendanceId, EAttendanceStatus status) {
        Attendance attendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance not found with ID: " + attendanceId));
        attendance.setStatus(status);
        return attendanceRepository.save(attendance);
    }




}
