package com.patterns.friend.observer;

public interface WeatherSubject {
    void registerDisplay(DisplayDevice display);
    void removeDisplay(DisplayDevice display);
    void notifyDisplays();
}
