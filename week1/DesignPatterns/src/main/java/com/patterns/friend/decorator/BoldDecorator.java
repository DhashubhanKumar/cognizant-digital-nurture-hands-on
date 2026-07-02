package com.patterns.friend.decorator;

public class BoldDecorator extends TextFormatterDecorator {
    public BoldDecorator(TextFormatter formatter) {
        super(formatter);
    }

    @Override
    public String format(String text) {
        return "**" + super.format(text) + "**";
    }
}
