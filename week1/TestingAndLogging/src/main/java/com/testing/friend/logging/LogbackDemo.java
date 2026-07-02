package com.testing.friend.logging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LogbackDemo {

    public void demonstrateLogging() {
        log.error("FriendLog: This is an error message");
        log.warn("FriendLog: This is a warning message");
    }

    public void demonstrateParameterizedLogging(String systemName, int taskCount) {
        log.info("System initialized. Name: {}, Active tasks: {}", systemName, taskCount);
    }
}
