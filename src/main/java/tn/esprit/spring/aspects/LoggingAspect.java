package tn.esprit.spring.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class LoggingAspect {

    // S'exécute avant chaque méthode publique des classes du package Services
    @Before("execution( public * tn.esprit.spring.Services.*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        log.info("Debut methode : " + joinPoint.getSignature().getName() + " : ");
    }
}
