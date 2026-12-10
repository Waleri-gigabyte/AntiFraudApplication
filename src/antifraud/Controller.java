package antifraud;

import antifraud.DTO.TransactionRequest;
import antifraud.DTO.TransactionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class Controller {

    private final TransactionService service;

    @PostMapping("/api/antifraud/transaction")
    public ResponseEntity<TransactionResponse> postTransaction(
            @Valid @RequestBody TransactionRequest request
    ){
        return ResponseEntity.ok(service.verification(request));
    }

    @PostMapping("/actuator/shutdown")
    public void shutdown (){
        shutdown();
    }

}
