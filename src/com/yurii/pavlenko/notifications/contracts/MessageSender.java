package com.yurii.pavlenko.notifications.contracts;

/**
 * Universal contract for message delivery services.
 */
public interface MessageSender {
    /**
     * Sends a text message through a specific channel.
     * @param text The content to be delivered.
     */
    void send(String text);
}