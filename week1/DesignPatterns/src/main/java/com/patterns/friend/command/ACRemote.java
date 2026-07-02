package com.patterns.friend.command;

public class ACRemote {
    private ACCommand command;

    public void setCommand(ACCommand command) {
        this.command = command;
    }

    public void pressButton() {
        if (command != null) {
            command.execute();
        }
    }
}
