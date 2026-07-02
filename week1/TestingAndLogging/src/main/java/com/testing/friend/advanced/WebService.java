package com.testing.friend.advanced;

public class WebService {
    private final WebClient webClient;

    public WebService(WebClient webClient) {
        this.webClient = webClient;
    }

    public String fetchPayload() {
        return "Payload: " + webClient.get();
    }
}
