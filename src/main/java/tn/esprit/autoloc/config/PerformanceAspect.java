
package tn.esprit.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* tn.esprit.autoloc.service..*.*(..))")
    public Object mesurerPerformance(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long debut = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } finally {

            long fin = System.currentTimeMillis();
            long duree = fin - debut;

            String methode = joinPoint.getSignature().getName();

            log.info("Méthode : " + methode
                    + " | Temps : " + duree + " ms");

            if (duree > 1000) {
                log.warn("ATTENTION : méthode lente : "
                        + methode + " (" + duree + " ms)");
            }
        }
    }
}
