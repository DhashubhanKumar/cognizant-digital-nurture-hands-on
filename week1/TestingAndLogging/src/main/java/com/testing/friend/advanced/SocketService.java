package com.testing.friend.advanced;

public class SocketService {
    private final SocketClient socketClient;

    public SocketService(SocketClient socketClient) {
        this.socketClient = socketClient;
    }

    public String connectSocket() {
        return "Socket: " + socketClient.establishConnection();
    }
}
