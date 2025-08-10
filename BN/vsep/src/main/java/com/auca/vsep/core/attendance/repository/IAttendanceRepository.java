package com.auca.vsep.core.attendance.repository;

import com.auca.vsep.core.attendance.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface IAttendanceRepository extends JpaRepository<Attendance, UUID> {
    List<Attendance> findByEventId(UUID eventId);

    List<Attendance> findByUserId(UUID userId);

}
