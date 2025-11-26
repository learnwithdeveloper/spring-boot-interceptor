package com.spring.interceptor.interceptors;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAOP {

 @Around("@annotation(auditable)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint, Auditable auditable) throws Throwable {

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();

        System.out.println("AOP EVENT: " + auditable.event());
        System.out.println(joinPoint.getSignature() + " executed in " + (endTime - startTime) + "ms");

        return result;
    }
}
