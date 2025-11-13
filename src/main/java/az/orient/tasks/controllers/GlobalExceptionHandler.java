package az.orient.tasks.controllers;

import az.orient.tasks.domain.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice //bütün controller-lərə şamil olunur. Yəni fərq etməz hansı controller-də xəta olsun → burda tutulacaq.
public class GlobalExceptionHandler {

    @ExceptionHandler({IllegalArgumentException.class}) //Əgər IllegalArgumentException atılsa → bu method işə düşecek.
    public ResponseEntity<ErrorResponse> handleException(RuntimeException ex, WebRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}
