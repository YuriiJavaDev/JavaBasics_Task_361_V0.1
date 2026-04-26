package com.yurii.pavlenko.notifications.modules;

import com.yurii.pavlenko.notifications.contracts.MessageSender;

/**
 * Specific implementation for sending messages via Email.
 */
public class EmailSender implements MessageSender {
    @Override
    public void send(String text) {
        System.out.println("Email sent: " + text);
    }
}