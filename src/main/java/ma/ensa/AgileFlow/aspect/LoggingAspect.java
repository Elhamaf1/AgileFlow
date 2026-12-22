package ma.ensa.AgileFlow.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

@Slf4j
@Aspect
@Component
@Order(1)
public class LoggingAspect {

    // ---------- Points de coupure (Pointcut) ----------

    // execution : toutes les méthodes des services, sauf AuthService (mots de passe)
    @Pointcut("execution(* ma.ensa.AgileFlow.service.*.*(..)) "
            + "&& !execution(* ma.ensa.AgileFlow.service.AuthService.*(..))")
    public void serviceLayer() {}

    // within : toutes les méthodes des contrôleurs
    @Pointcut("within(ma.ensa.AgileFlow.controller.*)")
    public void webLayer() {}

    // @annotation : seulement les endpoints qui modifient des données (hors AuthController)
    @Pointcut("within(ma.ensa.AgileFlow.controller.*) "
            + "&& !within(ma.ensa.AgileFlow.controller.AuthController) && ("
            + "@annotation(org.springframework.web.bind.annotation.PostMapping) || "
            + "@annotation(org.springframework.web.bind.annotation.PutMapping) || "
            + "@annotation(org.springframework.web.bind.annotation.DeleteMapping))")
    public void modifications() {}

    // ---------- Couche web : @Before ----------

    @Before("webLayer()")
    public void logRequete(JoinPoint joinPoint) {
        HttpServletRequest request = getRequest();
        String methode = joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();

        if (request != null) {
            log.info("[WEB] {} {} -> {}", request.getMethod(), request.getRequestURI(), methode);
        } else {
            log.info("[WEB] {}", methode);
        }
    }

    @Before("modifications()")
    public void logModification(JoinPoint joinPoint) {
        log.warn("[AUDIT] Modification de données via {}.{} (cible : {})",
                joinPoint.getSignature().getDeclaringType().getSimpleName(),
                joinPoint.getSignature().getName(),
                joinPoint.getTarget().getClass().getSimpleName());
    }

    // ---------- Couche service : @Before, @AfterReturning, @AfterThrowing, @After ----------

    @Before("serviceLayer()")
    public void logEntree(JoinPoint joinPoint) {
        log.debug("[SERVICE] -> {} args={}",
                joinPoint.getSignature().toShortString(),
                formaterArguments(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "serviceLayer()", returning = "resultat")
    public void logSortie(JoinPoint joinPoint, Object resultat) {
        String resume = (resultat instanceof Collection<?> c)
                ? c.size() + " élément(s)"
                : (resultat == null ? "void/null" : resultat.getClass().getSimpleName());
        log.debug("[SERVICE] <- {} : {}", joinPoint.getSignature().toShortString(), resume);
    }

    // log seulement : l'exception continue ensuite vers le GlobalExceptionHandler
    @AfterThrowing(pointcut = "serviceLayer()", throwing = "ex")
    public void logException(JoinPoint joinPoint, Throwable ex) {
        log.warn("[SERVICE] !! {} a levé {} : {}",
                joinPoint.getSignature().toShortString(),
                ex.getClass().getSimpleName(),
                ex.getMessage());
    }

    // exécuté dans tous les cas (succès ou exception)
    @After("serviceLayer()")
    public void logFin(JoinPoint joinPoint) {
        log.trace("[SERVICE] fin de {}", joinPoint.getSignature().toShortString());
    }

    // ---------- méthodes privées ----------

    private HttpServletRequest getRequest() {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return (attributes != null) ? attributes.getRequest() : null;
    }

    // valeurs simples seulement (id, texte, enum) ; pour un DTO, on affiche le nom de la classe
    // afin de ne jamais écrire un mot de passe dans les logs
    private String formaterArguments(Object[] args) {
        return Arrays.stream(args)
                .map(a -> (a == null) ? "null"
                        : (a instanceof Number || a instanceof Enum<?> || a instanceof CharSequence)
                        ? a.toString()
                        : a.getClass().getSimpleName())
                .collect(Collectors.joining(", ", "[", "]"));
    }
}