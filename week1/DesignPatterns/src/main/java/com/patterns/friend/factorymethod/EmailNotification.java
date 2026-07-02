package com.patterns.friend.factorymethod;

public class EmailNotification implements Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Dispatcher: Dispatching email alert -> " + message);
    }
}
