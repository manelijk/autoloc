
package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class ExceptionHandlingAspect {

    @AfterThrowing(
            pointcut = "execution(* tn.esprit.autoloc.service..*.*(..))",
            throwing = "exception"
    )
    public void gererException(JoinPoint joinPoint,
                               Throwable exception) {

        String methode = joinPoint.getSignature().getName();

        String typeException =
                exception.getClass().getSimpleName();

        String message = exception.getMessage();

        log.error("===== EXCEPTION DETECTEE =====");
        log.error("Methode : " + methode);
        log.error("Type exception : " + typeException);
        log.error("Message erreur : " + message);
    }
}
