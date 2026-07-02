package com.patterns.friend.observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements WeatherSubject {
    private final List<DisplayDevice> displays = new ArrayList<>();
    private double temperature;
    private double humidity;

    public void setWeatherData(double temp, double hum) {
        this.temperature = temp;
        this.humidity = hum;
        notifyDisplays();
    }

    @Override
    public void registerDisplay(DisplayDevice display) {
        if (display != null && !displays.contains(display)) {
            displays.add(display);
        }
    }

    @Override
    public void removeDisplay(DisplayDevice display) {
        displays.remove(display);
    }

    @Override
    public void notifyDisplays() {
        for (DisplayDevice display : displays) {
            display.update(temperature, humidity);
        }
    }
}
