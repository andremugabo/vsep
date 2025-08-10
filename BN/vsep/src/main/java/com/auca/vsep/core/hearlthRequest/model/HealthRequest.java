package com.auca.vsep.core.hearlthRequest.model;

import com.auca.vsep.core.base.AbstractBaseEntity;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.util.healthRequest.EHealthRequestStatus;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "health_requests")
public class HealthRequest extends AbstractBaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;


    @Column(nullable = false, length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "health_status", nullable = false)
    private EHealthRequestStatus status = EHealthRequestStatus.PENDING;;

    private String resolutionNotes;



}