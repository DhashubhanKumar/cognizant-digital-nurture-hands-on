package com.patterns.friend.dependencyinjection;

public class EmailMessageServiceImpl implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.printf("Message Service: Sending secure email containing: \"%s\" to: %s%n", message, recipient);
    }
}
