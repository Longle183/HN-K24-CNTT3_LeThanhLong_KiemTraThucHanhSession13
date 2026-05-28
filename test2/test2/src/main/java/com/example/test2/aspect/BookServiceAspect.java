package com.example.test2.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class BookServiceAspect {

    @Pointcut("execution(* com.example.library.service.*.*(..))")
    public void serviceMethods() {
    }

    @Before("serviceMethods()")
    public void beforeMethod(JoinPoint joinPoint) {
        log.info("Before - Method: {}, Args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void afterReturningMethod(JoinPoint joinPoint, Object result) {
        log.info("AfterReturning - Method: {}, Result: {}",
                joinPoint.getSignature().getName(),
                result);
    }

    @AfterThrowing(pointcut = "serviceMethods()", throwing = "ex")
    public void afterThrowingMethod(JoinPoint joinPoint, Exception ex) {
        log.error("AfterThrowing - Method: {}, Error: {}",
                joinPoint.getSignature().getName(),
                ex.getMessage());
    }
}
