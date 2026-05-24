package com.example.session08_tr211_bai2.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SanitationAspect {
    @Around("execution(* com.flight.service.BookingService.bookTicket(..))")
    public Object sanitizeName(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        if (args.length > 1 && args[1] instanceof String) {
            String name = (String) args[1];
            args[1] = name.trim().toUpperCase();
        }
        return joinPoint.proceed(args);
    }
}