package com.yurii.pavlenko.notifications.services;

import com.yurii.pavlenko.notifications.contracts.MessageSender;

/**
 * High-level notification service.
 * It is decoupled from specific delivery methods via Dependency Injection.
 */
public class Notification {
    private final MessageSender sender;

    /**
     * Constructor injection: we provide the specific sender from the outside.
     * @param sender An object that implements the MessageSender interface.
     */
    public Notification(MessageSender sender) {
        this.sender = sender;
    }

    /**
     * Triggers the notification process using the provided sender.
     * @param text The message to notify the user with.
     */
    public void notifyUser(String text) {
        sender.send(text);
    }
}