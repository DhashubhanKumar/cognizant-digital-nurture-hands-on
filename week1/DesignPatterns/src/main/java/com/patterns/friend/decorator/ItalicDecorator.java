package com.patterns.friend.decorator;

public class ItalicDecorator extends TextFormatterDecorator {
    public ItalicDecorator(TextFormatter formatter) {
        super(formatter);
    }

    @Override
    public String format(String text) {
        return "*" + super.format(text) + "*";
    }
}
