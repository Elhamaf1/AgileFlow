package ma.ensa.AgileFlow.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint ;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@Order(2)
public class PerformanceAspect {

    private static final long SEUIL_MS = 500;

    // réutilise le pointcut défini dans LoggingAspect
    @Around("ma.ensa.AgileFlow.aspect.LoggingAspect.serviceLayer()")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();   // exécute la vraie méthode du service
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String methode = joinPoint.getSignature().toShortString();

            if (duree > SEUIL_MS) {
                log.warn("[PERF] {} est lente : {} ms", methode, duree);
            } else {
                log.debug("[PERF] {} : {} ms", methode, duree);
            }
        }
    }
}