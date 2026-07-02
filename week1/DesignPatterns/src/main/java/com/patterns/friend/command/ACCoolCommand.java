package com.patterns.friend.command;

public class ACCoolCommand implements ACCommand {
    private final SmartAC ac;

    public ACCoolCommand(SmartAC ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.setCoolingMode();
    }
}
