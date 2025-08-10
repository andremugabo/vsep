package com.auca.vsep.core.systemAlert.service;

import com.auca.vsep.core.systemAlert.model.SystemAlert;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.util.systemAlert.ESystemAlertType;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface ISystemAlertService {
    SystemAlert createAlert(SystemAlert alert);
    SystemAlert updateAlert(SystemAlert alert);
    SystemAlert deleteAlert(UUID id);
    List<SystemAlert> getAllAlert();
    List<SystemAlert> getReadAlert(Boolean isRead);
    List<SystemAlert> getActive(Boolean active);
    SystemAlert firstMsgRead(Boolean isRead, UUID id);
    List<SystemAlert> findByUser(UUID id);
    void  createWelcomeAlert(User user);
    void createSystemAlert(User user, String message, ESystemAlertType type);
    long countSystemAlerts(Date startDate, Date endDate);

}
