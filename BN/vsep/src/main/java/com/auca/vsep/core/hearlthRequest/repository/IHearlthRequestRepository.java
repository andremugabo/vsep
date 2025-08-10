package com.auca.vsep.core.hearlthRequest.repository;

import com.auca.vsep.core.hearlthRequest.model.HealthRequest;
import com.auca.vsep.core.util.healthRequest.EHealthRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.UUID;


@Repository
public interface IHearlthRequestRepository extends JpaRepository<HealthRequest, UUID> {
    List<HealthRequest> findByUser_Id(UUID userId);
    List<HealthRequest> findByStatus(EHealthRequestStatus status);


}
