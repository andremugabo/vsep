package com.auca.vsep.core.attendance.model;

import com.auca.vsep.core.base.AbstractBaseEntity;
import com.auca.vsep.core.umugandaEvent.model.UmugandaEvent;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.util.attendance.EAttendanceStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class Attendance extends AbstractBaseEntity {
    @ManyToOne
    @JoinColumn(name = "userId", referencedColumnName = "id")
    private User user;
    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "eventId", referencedColumnName = "id")
    private UmugandaEvent event;
    @Column(name = "attendance_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private EAttendanceStatus status;

}