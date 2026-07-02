package com.patterns.friend.dependencyinjection;

public class UserNotifier {
    private final MessageService messageService;

    // Constructor Injection
    public UserNotifier(MessageService messageService) {
        if (messageService == null) {
            throw new IllegalArgumentException("Dependency MessageService cannot be null");
        }
        this.messageService = messageService;
    }

    public void notifyUser(String message, String email) {
        messageService.sendMessage(message, email);
    }
}
