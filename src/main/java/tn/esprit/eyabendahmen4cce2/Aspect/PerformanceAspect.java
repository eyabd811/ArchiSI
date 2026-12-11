package tn.esprit.eyabendahmen4cce2.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.eyabendahmen4cce2.Services..*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String methode = joinPoint.getSignature().getName();

            log.info("Méthode {}() exécutée en {} ms", methode, duree);

            if (duree > SEUIL_MS) {
                log.warn("Méthode lente : {}() a dépassé {} ms ({} ms)", methode, SEUIL_MS, duree);
            }
        }
    }
}