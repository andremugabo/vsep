package com.auca.vsep.core.umugandaEvent.model;

import com.auca.vsep.core.attendance.model.Attendance;
import com.auca.vsep.core.base.AbstractBaseEntity;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.util.umugandaEvent.ELocation;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class UmugandaEvent extends AbstractBaseEntity {
    private String description;
    @Enumerated(EnumType.STRING)
    private ELocation location;
    private LocalDate date;
    @JsonManagedReference
    @OneToMany(mappedBy = "event")
    private List<Attendance> attendanceList;
}