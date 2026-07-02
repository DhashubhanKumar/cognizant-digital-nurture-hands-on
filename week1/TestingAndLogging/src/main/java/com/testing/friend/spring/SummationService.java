package com.testing.friend.spring;

import org.springframework.stereotype.Service;

@Service
public class SummationService {
    public int sum(int x, int y) {
        return x + y;
    }
}
