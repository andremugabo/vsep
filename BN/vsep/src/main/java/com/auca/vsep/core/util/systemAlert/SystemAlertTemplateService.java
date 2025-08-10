package com.auca.vsep.core.util.systemAlert;


import com.auca.vsep.core.users.model.User;
import org.springframework.stereotype.Service;

@Service
public class SystemAlertTemplateService {
    public String getTemplateMessage(ESystemAlertType type, User user) {
        switch (type) {
            case WELCOME:
                return "Welcome " + user.getFirstName() + "! We're glad to have you.";
            case HEALTH_REQUEST:
                return "Hi " + user.getFirstName() + ", your health request has been received.";
            case UMUGANDA_EVENT_CREATED:
                return "New Umuganda event has been created. Check it out!";
            case UMUGANDA_REMINDER:
                return "Reminder: You have an upcoming Umuganda activity.";
            case EVENT_UPDATE:
                return "An event you're following has been updated.";
            case APPROVAL:
                return "Your request has been approved.";
            case REJECTION:
                return "Your request has been rejected.";
            case ALERT:
                return "You have a new system alert.";
            case GENERAL:
            default:
                return "You have a new notification.";
        }
    }
}
