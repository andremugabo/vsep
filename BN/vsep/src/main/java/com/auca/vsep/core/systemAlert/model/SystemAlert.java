package com.auca.vsep.core.systemAlert.model;

import com.auca.vsep.core.base.AbstractBaseEntity;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.util.systemAlert.ESystemAlertType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class SystemAlert extends AbstractBaseEntity {
    @ManyToOne
    //@JsonBackReference
    @JsonIgnore
    @JoinColumn(name = "user_Id", referencedColumnName = "id")
    private User user;
    @Column(name="notification_message", columnDefinition = "TEXT")
    private String message;
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ESystemAlertType type;
    @Column(name = "is_read", nullable = false)
    private Boolean isRead = Boolean.FALSE;
}