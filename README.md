# Notification Service: Dependency Injection (JavaBasics_Task_361_V0.1)

## 📖 Description
Hard-coding dependencies makes software rigid and difficult to test. This project demonstrates **Decoupling** through the Dependency Injection pattern. By creating a `Notification` class that accepts a `MessageSender` interface, we ensure that the notification logic is agnostic of the delivery method. Whether the system sends an Email, SMS, or Push notification, the `Notification` class remains unchanged. This is a fundamental principle used in enterprise frameworks to build scalable and maintainable systems.

## 📋 Requirements Compliance
- **Abstraction Layer**: Defined the `MessageSender` interface as a universal delivery contract.
- **Concrete Delivery**: Implemented `EmailSender` to fulfill the specific email protocol.
- **Inversion of Control**: Designed the `Notification` class to receive its sender dependency via constructor.
- **Functional Verification**: Demonstrated successful message routing through the abstraction layer.

## 🚀 Architectural Stack
- Java 8+ (Interfaces, Constructor Injection, Polymorphism)

## 🏗️ Implementation Details
- **MessageSender**: The interface providing the "send" contract.
- **EmailSender**: A specific delivery module for email messages.
- **Notification**: The high-level service that coordinates message delivery.
- **NotifyLauncherApp**: The system entry point for testing dependency injection.

## 📋 Expected result
```text
Email sent: Hello!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_361/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── NotifyLauncherApp.java
    │                 └── notifications/
    │                     ├── contracts/
    │                     │   └── MessageSender.java
    │                     ├── modules/
    │                     │   └── EmailSender.java
    │                     └── services/
    │                         └── Notification.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.notifications.contracts.MessageSender;
import com.yurii.pavlenko.notifications.modules.EmailSender;
import com.yurii.pavlenko.notifications.services.Notification;

public class NotifyLauncherApp {

    public static void main(String[] args) {

        MessageSender emailSender = new EmailSender();

        Notification notification = new Notification(emailSender);

        notification.notifyUser("Hello!");
    }
}
```
```java
package com.yurii.pavlenko.notifications.contracts;

public interface MessageSender {
    void send(String text);
}
```
```java
package com.yurii.pavlenko.notifications.services;

import com.yurii.pavlenko.notifications.contracts.MessageSender;

public class Notification {
    private final MessageSender sender;

    public Notification(MessageSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String text) {
        sender.send(text);
    }
}
```
```java
package com.yurii.pavlenko.notifications.modules;

import com.yurii.pavlenko.notifications.contracts.MessageSender;

public class EmailSender implements MessageSender {
    @Override
    public void send(String text) {
        System.out.println("Email sent: " + text);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
