package com.patterns.friend.command;

public class SmartAC {
    private String mode = "OFF";

    public void setCoolingMode() {
        mode = "COOL";
        System.out.println("AC is now running on COOLING mode (18°C).");
    }

    public void setHeatingMode() {
        mode = "HEAT";
        System.out.println("AC is now running on HEATING mode (26°C).");
    }

    public void turnOff() {
        mode = "OFF";
        System.out.println("AC has been turned OFF.");
    }

    public String getMode() {
        return mode;
    }
}
