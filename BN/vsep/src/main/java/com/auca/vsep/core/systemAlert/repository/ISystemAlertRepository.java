package com.auca.vsep.core.systemAlert.repository;


import com.auca.vsep.core.systemAlert.model.SystemAlert;
import com.auca.vsep.core.users.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ISystemAlertRepository extends JpaRepository<SystemAlert, UUID> {
    List<SystemAlert> findByUser(User user);
    List<SystemAlert> findByActive(Boolean active);
    List<SystemAlert> findByIsRead(Boolean isRead);
    long countByCreatedAtBetween(Date startDate, Date endDate);
    long countByCreatedAtAfter(Date startDate);
    long countByCreatedAtBefore(Date endDate);
}
