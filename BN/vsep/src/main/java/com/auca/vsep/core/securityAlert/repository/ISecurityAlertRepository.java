package com.auca.vsep.core.securityAlert.repository;


import com.auca.vsep.core.securityAlert.model.SecurityAlert;
import com.auca.vsep.core.util.securityAlert.EIssueType;
import com.auca.vsep.core.util.securityAlert.EStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ISecurityAlertRepository extends JpaRepository<SecurityAlert, UUID> {
    List<SecurityAlert> findAllByActiveTrue();
    Optional<SecurityAlert> findByIdAndActiveTrue(UUID id);
    List<SecurityAlert> findByUserIdAndActiveTrue(UUID userId);
    List<SecurityAlert> findByStatusAndActiveTrue(EStatus status);
    List<SecurityAlert> findByTypeAndActiveTrue(EIssueType type);

}


