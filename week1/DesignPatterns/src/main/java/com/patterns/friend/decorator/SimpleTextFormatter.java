package com.patterns.friend.decorator;

public class SimpleTextFormatter implements TextFormatter {
    @Override
    public String format(String text) {
        return text;
    }
}
