package com.example.session08_tr211_bai2.aspect;

import com.example.session08_tr211_bai2.model.entity.ErrorLog;
import com.example.session08_tr211_bai2.repository.ErrorLogRepository;
import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@AllArgsConstructor
public class FailureLoggingAspect {
    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(pointcut = "execution(* com.flight.service.*.*(..))", throwing = "ex")
    public void logError(JoinPoint joinPoint, Throwable ex) {
        ErrorLog errorLog = new ErrorLog();
        errorLog.setTimestamp(LocalDateTime.now());
        errorLog.setMethodName(joinPoint.getSignature().getName());
        errorLog.setExceptionMessage(ex.getMessage());

        errorLogRepository.save(errorLog);
    }
}