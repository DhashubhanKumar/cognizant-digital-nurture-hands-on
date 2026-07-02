package com.patterns.friend.observer;

public class MobileDisplay implements DisplayDevice {
    private final String userPhone;

    public MobileDisplay(String userPhone) {
        this.userPhone = userPhone;
    }

    @Override
    public void update(double temperature, double humidity) {
        System.out.printf("WeatherApp [%s]: Temp -> %.1f°C | Humidity -> %.1f%%%n", 
                userPhone, temperature, humidity);
    }
}
