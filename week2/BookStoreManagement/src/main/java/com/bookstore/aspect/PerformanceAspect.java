package com.bookstore.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger LOG = LoggerFactory.getLogger(PerformanceAspect.class);

    @Before("execution(* com.bookstore.service.*.*(..))")
    public void logMethodEntry(org.aspectj.lang.JoinPoint jp) {
        LOG.info(">>> Entering method: {}", jp.getSignature().getName());
    }

    @AfterReturning(pointcut = "execution(* com.bookstore.service.*.*(..))", returning = "result")
    public void logMethodExit(org.aspectj.lang.JoinPoint jp, Object result) {
        LOG.info("<<< Exiting method: {} with result: {}", jp.getSignature().getName(), result);
    }

    @Around("execution(* com.bookstore.controller.*.*(..))")
    public Object measureTime(ProceedingJoinPoint pjp) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object output = pjp.proceed();
        long timeTaken = System.currentTimeMillis() - startTime;
        LOG.info("Method {} took {} ms", pjp.getSignature().toShortString(), timeTaken);
        return output;
    }
}
