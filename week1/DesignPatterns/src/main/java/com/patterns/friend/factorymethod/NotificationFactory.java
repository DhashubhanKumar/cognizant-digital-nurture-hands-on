package com.patterns.friend.factorymethod;

public abstract class NotificationFactory {
    public abstract Notification createNotification();

    public void deliver(String message) {
        Notification notification = createNotification();
        notification.sendNotification(message);
    }
}
