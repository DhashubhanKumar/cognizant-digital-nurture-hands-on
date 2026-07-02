package com.testing.friend.advanced;

import com.testing.friend.model.NumberChecker;
import com.testing.friend.model.CustomExceptionThrower;
import com.testing.friend.model.DelaySimulator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class JUnitAdvancedFriendTest {

    private final NumberChecker checker = new NumberChecker();
    private final CustomExceptionThrower thrower = new CustomExceptionThrower();
    private final DelaySimulator simulator = new DelaySimulator();

    @Order(1)
    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5, 7, 9})
    public void testOddNumbers(int number) {
        assertTrue(checker.isOdd(number));
    }

    @Order(2)
    @Test
    public void testException() {
        assertThrows(IllegalArgumentException.class, () -> {
            thrower.validateString("");
        });
    }

    @Order(3)
    @Test
    public void testTimeout() {
        assertTimeout(Duration.ofMillis(300), () -> {
            simulator.executeDelay(50);
        });
    }
}
