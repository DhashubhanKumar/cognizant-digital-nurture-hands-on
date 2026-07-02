package com.patterns.friend.factorymethod;

public class SMSNotification implements Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Dispatcher: Dispatching mobile SMS text -> " + message);
    }
}
