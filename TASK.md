### You're creating a notification service for your application. Your core notification logic should be independent of how messages are sent—whether by email, SMS, or something else.

#### - Define a "message sender contract"—a MessageSender interface with a void send(String text) method.

#### - Implement this contract in the EmailSender class, which, when send() is called, will display "Email sent: " followed by the message text.

#### - Now create a Notification class. This class shouldn't "know" how to send messages; instead, it will receive a "sender" (a MessageSender object) through its constructor. Inside Notification, create a notifyUser(String text) method that simply calls send(text) on the MessageSender passed to it.

#### - In the main part of your program, create a Notification, passing it an EmailSender as the sending method. Then call notifyUser("Hello!") and verify that the message was sent via email.

```java
public class NotifyLauncherApp {
    public static void main(String[] args) {
        // Implement the EmailSender implementation in Notification
        MessageSender emailSender = new EmailSender();
        Notification notification = new Notification(emailSender);

        // Test sending the notification
        notification.notifyUser("Hello!"); // Expected output: "Email sent: Hello!"
    }
}
```
