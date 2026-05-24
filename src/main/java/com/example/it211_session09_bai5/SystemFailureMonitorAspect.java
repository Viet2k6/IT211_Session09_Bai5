package com.example.it211_session09_bai5;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(pointcut = "execution(* com.example.it211_session09_bai5.OrderService.*(..))", throwing = "ex")
    public void monitorException(JoinPoint joinPoint, Throwable ex) {
        try {
            MDC.put("requestId", UUID.randomUUID().toString());
            log.error("Sự cố tại {}.{}(): {}", 
                    joinPoint.getSignature().getDeclaringTypeName(),
                    joinPoint.getSignature().getName(),
                    ex.getMessage(), 
                    ex);
            
        } finally {
            MDC.clear();
        }
    }
}
