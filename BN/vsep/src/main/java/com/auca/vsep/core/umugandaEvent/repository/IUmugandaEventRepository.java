package com.auca.vsep.core.umugandaEvent.repository;

import com.auca.vsep.core.umugandaEvent.model.UmugandaEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Repository
public interface IUmugandaEventRepository extends JpaRepository<UmugandaEvent, UUID> {
    List<UmugandaEvent> findByDateAfter(Date date);

}
