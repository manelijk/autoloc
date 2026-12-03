package tn.esprit.autoloc.config;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j

public class LoggingAspect {
    @After("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {

        String methodeName = joinPoint.getSignature().getName();
        Object[] parameters = joinPoint.getArgs();

        log.info("Before - Methode appelee : " + methodeName);
    }
}
