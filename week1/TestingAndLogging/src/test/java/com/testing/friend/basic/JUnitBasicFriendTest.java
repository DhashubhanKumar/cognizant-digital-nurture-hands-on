package com.testing.friend.basic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class JUnitBasicFriendTest {

    private Set<Integer> numberSet;

    @BeforeEach
    public void setUp() {
        numberSet = new HashSet<>();
        numberSet.add(10);
        numberSet.add(20);
    }

    @AfterEach
    public void tearDown() {
        numberSet.clear();
    }

    @Test
    public void testSetAssertions() {
        assertEquals(2, numberSet.size());
        assertTrue(numberSet.contains(10));
        assertFalse(numberSet.contains(30));
        assertNotNull(numberSet);
    }
}
