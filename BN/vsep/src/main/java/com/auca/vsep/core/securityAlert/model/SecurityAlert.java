package com.auca.vsep.core.securityAlert.model;

import com.auca.vsep.core.base.AbstractBaseEntity;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.util.securityAlert.EIssueType;
import com.auca.vsep.core.util.securityAlert.EStatus;
import com.auca.vsep.core.util.umugandaEvent.ELocation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class SecurityAlert extends AbstractBaseEntity {
    @ManyToOne
    @JoinColumn(name = "userId", referencedColumnName = "id")
    private User user;

    private String description;

    @Enumerated(EnumType.STRING)
    private ELocation location;

    @Enumerated(EnumType.STRING)
    private EIssueType type;

    @Enumerated(EnumType.STRING)
    private EStatus status;

    @Column(length = 1000)
    private String response;
}
