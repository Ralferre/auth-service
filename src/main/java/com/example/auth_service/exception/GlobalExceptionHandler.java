package com.example.auth_service.exception;

import com.example.auth_service.exception.dto.CustomErrorResponseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
    private ResponseEntity<Object> buildErrorResponse(
            HttpStatus status,
            String message,
            WebRequest request
    ) {
        CustomErrorResponseException error = new CustomErrorResponseException(
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getDescription(false).replace("uri=", "")
        );

        return new ResponseEntity<>(error, status);
    }

    @ExceptionHandler(InvalidLoginException.class)
    public ResponseEntity<Object> handleInvalidLogin(
            InvalidLoginException ex,
            WebRequest request) {

        return buildErrorResponse(
                HttpStatus.UNAUTHORIZED,
                "Usuário ou senha inválidos.",
                request
        );
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<Object> handleUserAlreadyExists(
            UserAlreadyExistsException ex,
            WebRequest request) {

        return buildErrorResponse(
                HttpStatus.CONFLICT,
                "Usuário já existente.",
                request
        );
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Object> handleAccessDenied(
            AccessDeniedException ex,
            WebRequest request) {

        return buildErrorResponse(
                HttpStatus.FORBIDDEN,
                "Você não tem permissão para acessar este recurso.",
                request
        );
    }
}
