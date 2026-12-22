package ma.ensa.AgileFlow.exception;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 400 - Erreurs de validation des DTO (@Valid sur le body)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> erreurs = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                erreurs.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erreurs);
    }

    // 400 - Validation sur @PathVariable / @RequestParam
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, String>> handleConstraint(
            ConstraintViolationException ex) {

        return construireReponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // 400 - Body absent ou JSON invalide (ex : rôle qui n'existe pas dans l'enum)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleUnreadable(
            HttpMessageNotReadableException ex) {

        return construireReponse(HttpStatus.BAD_REQUEST,
                "Corps de la requête invalide ou manquant");
    }

    // 400 - Valeur invalide dans l'URL (ex : /statut/ABC ou /projets/abc)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        return construireReponse(HttpStatus.BAD_REQUEST,
                "Valeur invalide pour le paramètre '" + ex.getName() + "'");
    }

    // 400 - Erreurs métier ou paramètres incorrects
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(
            IllegalArgumentException ex) {

        return construireReponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // 404 - Ressource introuvable en base
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(
            EntityNotFoundException ex) {

        return construireReponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // 404 - URL inexistante (ton cas : /api/projets/1/membres)
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Map<String, String>> handleNoResource(
            NoResourceFoundException ex) {

        return construireReponse(HttpStatus.NOT_FOUND,
                "Endpoint introuvable : " + ex.getResourcePath());
    }

    // 405 - Mauvaise méthode HTTP (GET au lieu de POST...)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, String>> handleMethodNotSupported(
            HttpRequestMethodNotSupportedException ex) {

        return construireReponse(HttpStatus.METHOD_NOT_ALLOWED, ex.getMessage());
    }

    // 409 - Doublons, contraintes de base violées
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleConflict(
            DataIntegrityViolationException ex) {

        return construireReponse(HttpStatus.CONFLICT,
                "Cette opération entre en conflit avec les données existantes.");
    }

    // 409 - Règle métier violée (ex : "déjà membre du projet")
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> handleIllegalState(
            IllegalStateException ex) {

        return construireReponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    // 500 - Erreurs inattendues : on log la cause réelle dans la console
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneral(Exception ex) {

        log.error("Erreur interne", ex);

        return construireReponse(HttpStatus.INTERNAL_SERVER_ERROR,
                "Une erreur interne est survenue.");
    }

    private ResponseEntity<Map<String, String>> construireReponse(
            HttpStatus status, String message) {

        Map<String, String> erreur = new HashMap<>();
        erreur.put("message", message);
        return ResponseEntity.status(status).body(erreur);
    }
}