package com.auca.vsep.core.users.model;

import com.auca.vsep.core.attendance.model.Attendance;
import com.auca.vsep.core.base.AbstractBaseEntity;
import com.auca.vsep.core.hearlthRequest.model.HealthRequest;
import com.auca.vsep.core.systemAlert.model.SystemAlert;
import com.auca.vsep.core.securityAlert.model.SecurityAlert;
import com.auca.vsep.core.util.user.EGender;
import com.auca.vsep.core.util.user.EUser;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "users")
public class User extends AbstractBaseEntity {
    private String firstName;
    private String lastName;
    @Column(nullable = false,unique = true)
    private String email;
    @Column(name="phone_number",nullable = false,unique = true)
    private String phone;
    @Enumerated(EnumType.STRING)
    @Column(name = "gender",nullable = false)
    private EGender gender;
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(name = "user_role")
    private EUser role;
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    List<Attendance> attendances;
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    List<HealthRequest> healthRequests;
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    List<SecurityAlert> securityAlerts;
    @OneToMany(mappedBy = "user")
    //@JsonManagedReference
    @JsonIgnore
    List<SystemAlert> systemAlerts;
    @Column(name = "last_active")
    private Instant lastActive;
}