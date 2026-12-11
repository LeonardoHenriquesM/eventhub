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
}