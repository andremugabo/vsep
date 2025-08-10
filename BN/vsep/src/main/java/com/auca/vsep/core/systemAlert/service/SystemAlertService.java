package com.auca.vsep.core.systemAlert.service;

import com.auca.vsep.core.systemAlert.model.SystemAlert;
import com.auca.vsep.core.systemAlert.repository.ISystemAlertRepository;
import com.auca.vsep.core.users.model.User;
import com.auca.vsep.core.users.repository.IUsersRepository;
import com.auca.vsep.core.util.systemAlert.ESystemAlertType;
import com.auca.vsep.core.util.systemAlert.SystemAlertTemplateService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class SystemAlertService implements ISystemAlertService{

    private final ISystemAlertRepository systemAlertRepository;
    private  final SystemAlertTemplateService systemAlertTemplateService;
    private final IUsersRepository usersRepository;


    @Override
    public SystemAlert createAlert(SystemAlert alert) {

        return systemAlertRepository.save(alert);
    }

    @Override
    public SystemAlert updateAlert(SystemAlert alert) {
        return null;
    }

    @Override
    public SystemAlert deleteAlert(UUID id) {
        return null;
    }

    @Override
    public List<SystemAlert> getAllAlert() {
        return systemAlertRepository.findByActive(Boolean.TRUE);
    }

    @Override
    public List<SystemAlert> getReadAlert(Boolean isRead) {
        return List.of();
    }

    @Override
    public List<SystemAlert> getActive(Boolean active) {
        return List.of();
    }

    @Override
    public SystemAlert firstMsgRead(Boolean isRead, UUID id) {
        Optional<SystemAlert> foundAlert = systemAlertRepository.findById(id);
        if(foundAlert.isPresent()){
            SystemAlert theSystemAlert = foundAlert.get();
            theSystemAlert.setIsRead(Boolean.TRUE);
            return  systemAlertRepository.save(theSystemAlert);
        } else {
            throw new EntityNotFoundException("System alert not found");
        }

    }

    @Override
    public List<SystemAlert> findByUser(UUID id) {
        User user = usersRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("User not found"));
        return systemAlertRepository.findByUser(user);
    }

    @Override
    public void createWelcomeAlert(User user) {
        String message = systemAlertTemplateService.getTemplateMessage(ESystemAlertType.WELCOME,user);
        SystemAlert alert = new SystemAlert();
        alert.setUser(user);
        alert.setType(ESystemAlertType.WELCOME);
        alert.setMessage(message);

        systemAlertRepository.save(alert);
    }

    @Override
    public void createSystemAlert(User user, String message, ESystemAlertType type) {
        SystemAlert alert = new SystemAlert();
        alert.setUser(user);
        alert.setMessage(message);
        alert.setType(type);
        alert.setIsRead(false);
        systemAlertRepository.save(alert);
    }

    @Override
    public long countSystemAlerts(Date startDate, Date endDate) {
        if (startDate != null && endDate != null) {
            return systemAlertRepository.countByCreatedAtBetween(startDate, endDate);
        } else if (startDate != null) {
            return systemAlertRepository.countByCreatedAtAfter(startDate);
        } else if (endDate != null) {
            return systemAlertRepository.countByCreatedAtBefore(endDate);
        }
        return systemAlertRepository.count();
    }
}
