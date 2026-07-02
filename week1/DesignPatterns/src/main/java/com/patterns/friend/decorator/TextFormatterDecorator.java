package com.patterns.friend.decorator;

public abstract class TextFormatterDecorator implements TextFormatter {
    protected final TextFormatter wrappedFormatter;

    public TextFormatterDecorator(TextFormatter formatter) {
        this.wrappedFormatter = formatter;
    }

    @Override
    public String format(String text) {
        return wrappedFormatter.format(text);
    }
}
