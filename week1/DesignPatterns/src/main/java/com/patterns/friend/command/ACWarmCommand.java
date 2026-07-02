package com.patterns.friend.command;

public class ACWarmCommand implements ACCommand {
    private final SmartAC ac;

    public ACWarmCommand(SmartAC ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.setHeatingMode();
    }
}
