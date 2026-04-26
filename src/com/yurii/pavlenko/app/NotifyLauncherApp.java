package com.yurii.pavlenko.app;

import com.yurii.pavlenko.notifications.contracts.MessageSender;
import com.yurii.pavlenko.notifications.modules.EmailSender;
import com.yurii.pavlenko.notifications.services.Notification;

/**
 * Main application demonstrating Dependency Injection in action.
 */
public class NotifyLauncherApp {

    public static void main(String[] args) {
        // Create the specific implementation (the dependency)
        MessageSender emailSender = new EmailSender();

        // Inject the dependency into the service
        Notification notification = new Notification(emailSender);

        // Perform the action
        notification.notifyUser("Hello!");
    }
}