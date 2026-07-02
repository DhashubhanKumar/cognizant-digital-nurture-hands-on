package com.testing.friend.spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class SummationServiceTest {

    @Autowired
    private SummationService summationService;

    @Test
    public void testSum() {
        assertEquals(10, summationService.sum(3, 7));
        assertEquals(0, summationService.sum(-4, 4));
    }
}
