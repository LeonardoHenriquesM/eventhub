package groupe13.esgi.gestionnaireEvenement.exception;

import groupe13.esgi.gestionnaireEvenement.dto.ReponseApi;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GestionnaireExceptions {

    @ExceptionHandler(ExceptionRessourcePasTrouve.class)
    public ResponseEntity<ReponseApi<Void>> handleNotFound(ExceptionRessourcePasTrouve ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ReponseApi.de(ex.getMessage(), null));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ReponseApi<Void>> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ReponseApi.de(msg, null));
    }
}